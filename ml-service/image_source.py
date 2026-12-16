import os
import re
from http.client import HTTPException as HTTPReadError
from pathlib import Path
from urllib.error import HTTPError
from urllib.parse import SplitResult, parse_qs, urlsplit
from urllib.request import HTTPRedirectHandler, build_opener

import cv2
import numpy as np
from fastapi import HTTPException

MAX_IMAGE_BYTES = 20 * 1024 * 1024
DOWNLOAD_TIMEOUT_SECONDS = 7
STORAGE_KEY = re.compile(r"[a-z0-9]+(/[a-z0-9-]+)*\.[a-z0-9]{2,4}")


class RejectRedirects(HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl):
        return None


DOWNLOADS = build_opener(RejectRedirects())


def load_image(storage_key: str, image_url: str | None) -> np.ndarray:
    if STORAGE_KEY.fullmatch(storage_key) is None:
        raise HTTPException(400, "Invalid storage key")

    try:
        if image_url is None:
            image = _read_local_image(storage_key)
        else:
            data = _download_image(image_url, storage_key)
            image = cv2.imdecode(np.frombuffer(data, dtype=np.uint8), cv2.IMREAD_COLOR)
    except cv2.error:
        raise HTTPException(422, "Cannot decode image") from None

    if image is None:
        raise HTTPException(422, "Cannot decode image")
    return image


def _read_local_image(storage_key: str) -> np.ndarray | None:
    root = Path("/data/files")
    path = root / storage_key
    if not root.is_dir():
        path = Path("test_images") / storage_key
        if not path.is_file():
            path = Path("test_images") / path.name
    if not path.is_file():
        raise HTTPException(404, "Image not found")
    return cv2.imread(str(path))


def _download_image(image_url: str, storage_key: str) -> bytes:
    _validate_image_url(image_url, storage_key)

    try:
        with DOWNLOADS.open(image_url, timeout=DOWNLOAD_TIMEOUT_SECONDS) as response:
            data = response.read(MAX_IMAGE_BYTES + 1)
    except HTTPError as error:
        error.close()
        if error.code == 404:
            raise HTTPException(404, "Image not found") from None
        raise HTTPException(503, "Image storage unavailable") from None
    except (OSError, HTTPReadError):
        raise HTTPException(503, "Image storage unavailable") from None

    if len(data) > MAX_IMAGE_BYTES:
        raise HTTPException(422, "Image exceeds the size limit")
    return data


def _validate_image_url(image_url: str, storage_key: str) -> None:
    try:
        url = urlsplit(image_url)
        endpoint = urlsplit(os.getenv("S3_ENDPOINT", ""))
        bucket = os.getenv("S3_BUCKET")
        path_style = os.getenv("S3_PATH_STYLE", "true") == "true"
        host = endpoint.hostname if path_style else f"{bucket}.{endpoint.hostname}"
        path = f"/{bucket}/{storage_key}" if path_style else f"/{storage_key}"

        uses_loopback_http = url.scheme == "http" and url.hostname in ("localhost", "127.0.0.1", "::1")
        if (
            bucket
            and endpoint.hostname
            and url.scheme == endpoint.scheme
            and (url.scheme == "https" or uses_loopback_http)
            and url.hostname == host
            and _port(url) == _port(endpoint)
            and url.path == path
            and url.username is None
            and url.password is None
            and not url.fragment
            and parse_qs(url.query).get("X-Amz-Signature")
        ):
            return
    except ValueError:
        pass

    raise HTTPException(400, "Invalid image URL")


def _port(url: SplitResult) -> int:
    if url.port is not None:
        return url.port
    return 443 if url.scheme == "https" else 80
