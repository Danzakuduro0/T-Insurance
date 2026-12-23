import os
import unittest
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from threading import Thread
from unittest.mock import patch

import cv2
import numpy as np
from fastapi.testclient import TestClient

from main import MODEL_VERSION, app


class AnalyzeS3ImageTest(unittest.TestCase):
    key = "claims/42/photo.jpg"
    path = f"/test-bucket/{key}"

    def setUp(self):
        self.requests = []
        self.status = 200
        self.redirect = None
        image = np.random.default_rng(42).integers(
            0, 256, (600, 800, 3), dtype=np.uint8
        )
        self.image = cv2.imencode(".jpg", image)[1].tobytes()

        case = self

        class BucketHandler(BaseHTTPRequestHandler):
            def do_GET(self):
                case.requests.append(self.path)
                self.send_response(case.status)
                if case.redirect:
                    self.send_header("Location", case.redirect)
                self.end_headers()
                if case.status == 200:
                    self.wfile.write(case.image)

            def log_message(self, format, *args):
                pass

        server = ThreadingHTTPServer(("127.0.0.1", 0), BucketHandler)
        Thread(target=server.serve_forever, kwargs={"poll_interval": 0.05}, daemon=True).start()
        self.addCleanup(server.server_close)
        self.addCleanup(server.shutdown)
        self.endpoint = f"http://127.0.0.1:{server.server_port}"
        self.enterContext(patch.dict(os.environ, {
            "S3_ENDPOINT": self.endpoint,
            "S3_BUCKET": "test-bucket",
            "S3_PATH_STYLE": "true",
        }))
        self.client = self.enterContext(TestClient(app))

    def analyze(self, path=path):
        url = f"{self.endpoint}{path}?X-Amz-Signature={'a' * 64}"
        return self.client.post("/analyze", json={
            "document_id": "17",
            "claim_id": "42",
            "storage_key": self.key,
            "model_version": "test",
            "document_type": "DAMAGE_PHOTO",
            "image_url": url,
        })

    def test_analyzes_downloaded_photo(self):
        response = self.analyze()
        self.assertEqual(response.status_code, 200, response.text)
        self.assertEqual(response.json()["document_id"], "17")
        result = response.json()
        self.assertTrue(result["quality"]["acceptable"])
        self.assertEqual(result["model_version"], MODEL_VERSION)
        self.assertTrue(self.client.get("/health").json()["model_loaded"])
        damage = result["damage"]
        self.assertEqual(len(damage["top_classes"]), 3)
        self.assertEqual(damage["top_classes"][0], {
            "label": damage["type"], "confidence": damage["confidence"],
        })
        self.assertIn(damage["type"], {"SCRATCH", "DENT", "BROKEN_GLASS", "HEADLIGHT_DAMAGE"})
        self.assertEqual(len(self.requests), 1)

    def test_dark_photo_is_not_classified(self):
        image = np.zeros((600, 800, 3), dtype=np.uint8)
        self.image = cv2.imencode(".jpg", image)[1].tobytes()
        response = self.analyze()
        self.assertEqual(response.status_code, 200, response.text)
        result = response.json()
        self.assertFalse(result["quality"]["acceptable"])
        self.assertIn("LOW_LIGHT", result["quality"]["issues"])
        self.assertIsNone(result["damage"])

    def test_missing_object_is_reported_as_missing(self):
        self.status = 404
        response = self.analyze()
        self.assertEqual(response.status_code, 404, response.text)
        self.assertEqual(len(self.requests), 1)

    def test_denied_download_can_be_retried_with_a_new_link(self):
        self.status = 403
        response = self.analyze()
        self.assertEqual(response.status_code, 503, response.text)
        self.assertEqual(response.json(), {"detail": "Image storage unavailable"})

    def test_undecodable_object_is_rejected(self):
        self.image = b"invalid image"
        self.assertEqual(self.analyze().status_code, 422)

    def test_only_the_requested_storage_key_is_read(self):
        response = self.analyze("/test-bucket/claims/42/different.jpg")
        self.assertEqual(response.status_code, 400, response.text)
        self.assertEqual(self.requests, [])

    def test_storage_redirect_is_not_followed(self):
        self.status = 302
        self.redirect = f"{self.endpoint}/elsewhere"
        response = self.analyze()
        self.assertEqual(response.status_code, 503, response.text)
        self.assertEqual(len(self.requests), 1)
