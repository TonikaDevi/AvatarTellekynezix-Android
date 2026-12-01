# Author: Tonika Devi Avanigadda
# SE 640 - Project 1: UI-02
# Avatar Tellekynezix Telemetry Test Server

from http.server import BaseHTTPRequestHandler, HTTPServer
import json
import random
import time


class TelemetryHandler(BaseHTTPRequestHandler):

    def do_GET(self):

        if self.path != "/telemetry":
            self.send_error(404, "Endpoint not found")
            return

        latency = round(random.uniform(20, 150), 1)
        throughput = round(random.uniform(100, 1000), 1)
        packet_loss = round(random.uniform(0, 5), 1)
        rssi = random.randint(-90, -40)
        snr = round(random.uniform(5, 25), 1)

        has_warning = packet_loss > 3 or latency > 120

        telemetry = {
            "connectionStatus": "CONNECTED",
            "latencyMs": latency,
            "throughputKbps": throughput,
            "packetLossPercent": packet_loss,
            "rssiDbm": rssi,
            "snrDb": snr,
            "avatarStatus": "WARNING" if has_warning else "ACTIVE",
            "warningMessage": (
                "High latency or packet loss detected"
                if has_warning else "No warnings"
            ),
            "timestamp": int(time.time() * 1000)
        }

        response = json.dumps(telemetry).encode("utf-8")

        self.send_response(200)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(response)))
        self.end_headers()
        self.wfile.write(response)


if __name__ == "__main__":

    server = HTTPServer(("127.0.0.1", 8000), TelemetryHandler)

    print("Avatar Telemetry Test Server Started")
    print("Endpoint: http://127.0.0.1:8000/telemetry")
    print("Press Ctrl+C to stop the server")

    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\nTelemetry server stopped")
    finally:
        server.server_close()
