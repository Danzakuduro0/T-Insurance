"""Анализ порога confidence для ML_REPORT.md (ТЗ разд. 6.4)."""
import argparse, json, os
import torch
import torch.nn.functional as F
from torchvision import transforms, models
from PIL import Image

TRANSFORM = transforms.Compose([
    transforms.Resize(256), transforms.CenterCrop(224), transforms.ToTensor(),
    transforms.Normalize([0.485, 0.456, 0.406], [0.229, 0.224, 0.225]),
])

def load_model(model_path, map_path, device):
    with open(map_path) as f:
        class_mapping = json.load(f)
    idx2label = {int(k): v for k, v in class_mapping.items()}
    model = models.resnet18()
    model.fc = torch.nn.Linear(model.fc.in_features, len(idx2label))
    model.load_state_dict(torch.load(model_path, map_location=device))
    return model.eval().to(device), idx2label

def collect_samples(val_path, idx2label):
    label2idx = {v: k for k, v in idx2label.items()}
    samples = []
    for cls in os.listdir(val_path):
        if cls not in label2idx:
            continue
        d = os.path.join(val_path, cls)
        for fn in sorted(os.listdir(d)):
            if fn.lower().endswith(('.jpg', '.jpeg', '.png')):
                samples.append((os.path.join(d, fn), label2idx[cls]))
    return samples

def main():
    p = argparse.ArgumentParser()
    p.add_argument('--val-path', required=True)
    p.add_argument('--model-path', default='best_model.pth')
    p.add_argument('--map-path', default='class_mapping.json')
    args = p.parse_args()

    device = torch.device('cuda' if torch.cuda.is_available() else 'cpu')
    model, idx2label = load_model(args.model_path, args.map_path, device)
    rows = []
    with torch.no_grad():
        for path, true_idx in collect_samples(args.val_path, idx2label):
            img = Image.open(path).convert('RGB')
            probs = F.softmax(model(TRANSFORM(img).unsqueeze(0).to(device)), dim=1)[0]
            conf, pred = probs.max(dim=0)
            rows.append((true_idx, pred.item(), conf.item()))

    n = len(rows)
    print(f'Изображений в валидации: {n}')
    acc = sum(t == pr for t, pr, c in rows) / n
    classes = sorted(idx2label)
    f1s, per_class = [], []
    for c in classes:
        tp = sum(t == c and pr == c for t, pr, _ in rows)
        fp = sum(t != c and pr == c for t, pr, _ in rows)
        fn = sum(t == c and pr != c for t, pr, _ in rows)
        prec = tp / (tp + fp) if tp + fp else 0.0
        rec = tp / (tp + fn) if tp + fn else 0.0
        f1 = 2 * prec * rec / (prec + rec) if prec + rec else 0.0
        f1s.append(f1)
        per_class.append((idx2label[c], tp, fp, fn, prec, rec, f1))
    macro_f1 = sum(f1s) / len(f1s)
    mean = lambda xs: sum(xs) / len(xs) if xs else 0.0
    cc = [c for t, pr, c in rows if t == pr]
    cw = [c for t, pr, c in rows if t != pr]

    print('\n=== Общие метрики ===')
    print(f'accuracy={acc:.4f}  macro_f1={macro_f1:.4f}')
    print(f'Средняя confidence верных: {mean(cc):.3f}, ошибочных: {mean(cw):.3f}')
    print('\n=== По классам ===')
    print('class | TP | FP | FN | precision | recall | F1')
    for name, tp, fp, fn, prec, rec, f1 in per_class:
        print(f'{name} | {tp} | {fp} | {fn} | {prec:.3f} | {rec:.3f} | {f1:.3f}')
    print('\n=== Пороги (ТЗ 6.4) ===')
    print('threshold | coverage % | selective accuracy % | в ручную проверку %')
    for t in [0.50, 0.55, 0.60, 0.65, 0.70, 0.75, 0.80]:
        covered = [r for r in rows if r[2] >= t]
        cov = len(covered) / n * 100
        sel = sum(t_ == pr for t_, pr, c in covered) / len(covered) * 100 if covered else 0.0
        print(f'{t:.2f} | {cov:.1f} | {sel:.1f} | {100 - cov:.1f}')

if __name__ == '__main__':
    main()