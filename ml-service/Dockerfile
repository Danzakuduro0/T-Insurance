FROM python:3.11-slim

# OpenCV + системные библиотеки для torch
RUN apt-get update && apt-get install -y --no-install-recommends \
    libglib2.0-0 \
    libgl1 \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# 1. Лёгкая CPU-версия PyTorch с официального сервера (обходит тормоза PyPI, (~180 МБ вместо 2.5 ГБ))
# Если GPU, заменить слово cpu в конце ссылки на cu121
RUN --mount=type=cache,target=/root/.cache/pip \
    pip install torch==2.1.1 torchvision==0.16.1 --index-url https://download.pytorch.org/whl/cpu

# 2. Остальные зависимости через зеркало (если меняются только они, torch берётся из кэша)
# torch и torchvision убраны из requirements.txt
COPY requirements.txt .
RUN --mount=type=cache,target=/root/.cache/pip \
    pip install -i https://mirrors.aliyun.com/pypi/simple/ -r requirements.txt

# Код + модель + маппинг
COPY main.py .
COPY class_mapping.json .
COPY best_model.pth .

EXPOSE 8000

CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]