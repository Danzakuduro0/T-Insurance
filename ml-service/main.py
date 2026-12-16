from fastapi import FastAPI
from pydantic import BaseModel, ConfigDict
from typing import List, Optional
import time
import cv2
import numpy as np
import os
import json
import logging

import torch
import torch.nn.functional as F
from torchvision import transforms, models
from PIL import Image

from image_source import load_image

# === ЛОГИРОВАНИЕ ===
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

# === КОНФИГУРАЦИЯ МОДЕЛИ ===
MODEL_VERSION = "resnet18-cardd-v1"
MODEL_PATH = os.getenv("MODEL_PATH", "best_model.pth")
CLASS_MAP_PATH = os.getenv("CLASS_MAP_PATH", "class_mapping.json")
CONFIDENCE_THRESHOLD = float(os.getenv("CONFIDENCE_THRESHOLD", "0.65"))
DEVICE = torch.device("cuda" if torch.cuda.is_available() else "cpu")

model = None
class_mapping = {}

# === ТРАНСФОРМАЦИИ (как при обучении) ===
transform = transforms.Compose([
    transforms.Resize(256),
    transforms.CenterCrop(224),
    transforms.ToTensor(),
    transforms.Normalize([0.485, 0.456, 0.406], [0.229, 0.224, 0.225])
])

app = FastAPI(title="T-Insurance ML Service")

# --- Модели (без изменений) ---
class AnalyzeRequest(BaseModel):
    model_config = ConfigDict(protected_namespaces=())
    document_id: str
    claim_id: str
    storage_key: str
    model_version: str
    document_type: str
    event_type: Optional[str] = None
    image_url: Optional[str] = None

class QualityResult(BaseModel):
    score: float
    acceptable: bool
    issues: List[str]

class DamageClass(BaseModel):
    label: str
    confidence: float

class DamageResult(BaseModel):
    type: str
    confidence: float
    top_classes: List[DamageClass]

class AnalyzeResponse(BaseModel):
    model_config = ConfigDict(protected_namespaces=())
    document_id: str
    quality: QualityResult
    damage: Optional[DamageResult] = None
    model_version: str
    processing_ms: int

# --- Загрузка модели ---
def load_model():
    global model, class_mapping
    
    if not os.path.exists(MODEL_PATH):
        logger.warning(f"Модель не найдена: {MODEL_PATH}. Классификация будет недоступна.")
        return
    if not os.path.exists(CLASS_MAP_PATH):
        logger.warning(f"Маппинг не найден: {CLASS_MAP_PATH}.")
        return
    
    with open(CLASS_MAP_PATH, 'r') as f:
        class_mapping = json.load(f)
    num_classes = len(class_mapping)
    
    model = models.resnet18()
    model.fc = torch.nn.Linear(model.fc.in_features, num_classes)
    model.load_state_dict(torch.load(MODEL_PATH, map_location=DEVICE, weights_only=True))
    model = model.to(DEVICE)
    model.eval()
    logger.info(f"Модель загружена на {DEVICE} ({num_classes} класса)")

@app.on_event("startup")
def startup_event():
    load_model()

# --- Логика проверки качества (ТЗ Раздел 6.3) ---
def check_quality(img: np.ndarray) -> QualityResult:
    issues = []
    gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)
    
    # 1. BLURRY (Laplacian variance < 100)
    laplacian_var = cv2.Laplacian(gray, cv2.CV_64F).var()
    if laplacian_var < 100:
        issues.append("BLURRY")
        
    # 2. Яркость (LOW_LIGHT < 40, OVEREXPOSED > 230)
    mean_brightness = np.mean(gray)
    if mean_brightness < 40:
        issues.append("LOW_LIGHT")
    elif mean_brightness > 230:
        issues.append("OVEREXPOSED")
        
    # 3. Разрешение (min сторона < 480 px)
    h, w = gray.shape
    if min(h, w) < 480:
        issues.append("LOW_RESOLUTION")
        
    score = 1.0
    if "BLURRY" in issues: score -= 0.4
    if "LOW_LIGHT" in issues or "OVEREXPOSED" in issues: score -= 0.3
    if "LOW_RESOLUTION" in issues: score -= 0.3
    score = max(0.0, min(1.0, score))
    
    return QualityResult(
        score=round(score, 2),
        acceptable=len(issues) == 0,
        issues=issues
    )

# --- Классификация повреждений ---
def classify_damage(img: np.ndarray) -> Optional[DamageResult]:
    if model is None:
        return None
        
    image = Image.fromarray(cv2.cvtColor(img, cv2.COLOR_BGR2RGB))
    input_tensor = transform(image).unsqueeze(0).to(DEVICE)
    
    with torch.no_grad():
        output = model(input_tensor)
        probs = F.softmax(output, dim=1)
        
    # Получаем top-3 предсказания
    top_probs, top_indices = torch.topk(probs, 3)
    
    top_classes = []
    for prob, idx in zip(top_probs[0], top_indices[0]):
        label = class_mapping[str(idx.item())]
        top_classes.append(DamageClass(label=label, confidence=round(prob.item(), 4)))
        
    return DamageResult(
        type=top_classes[0].label,
        confidence=top_classes[0].confidence,
        top_classes=top_classes
    )

# --- Эндпоинты ---
@app.get("/health")
def health_check():
    return {
        "status": "UP", 
        "model_version": MODEL_VERSION,
        "model_loaded": model is not None,
        "device": str(DEVICE),
        "threshold": CONFIDENCE_THRESHOLD
    }

@app.post("/analyze", response_model=AnalyzeResponse)
def analyze_image(request: AnalyzeRequest):
    start_time = time.monotonic()
    image = load_image(request.storage_key, request.image_url)
    quality = check_quality(image)
    damage = classify_damage(image) if quality.acceptable else None
    processing_ms = int((time.monotonic() - start_time) * 1000)

    return AnalyzeResponse(
        document_id=request.document_id,
        quality=quality,
        damage=damage,
        model_version=MODEL_VERSION,
        processing_ms=processing_ms
    )

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)