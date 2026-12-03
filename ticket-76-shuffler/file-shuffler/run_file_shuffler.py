# Author: Tonika Devi Avanigadda
# Course: SE 640 - Foundations of Software Engineering
# University: St. Cloud State University
# Engineering Ticket: #76
# Cross-platform File Shuffler Launcher

import sys
import subprocess
from pathlib import Path
from urllib.parse import urlparse
from urllib.request import url2pathname


def strip_file_prefix(path):
    if path.lower().startswith("file://"):
        parsed = urlparse(path)

        if parsed.netloc and parsed.netloc != "localhost":
            return url2pathname(
                "//" + parsed.netloc + parsed.path
            )

        return url2pathname(parsed.path)

    return path


def main(path):
    try:
        if not path or not path.strip():
            return "ERROR: Please select a directory."

        path = strip_file_prefix(path)
        directory = Path(path).expanduser().resolve()

        if not directory.is_dir():
            return f"ERROR: Directory does not exist: {directory}"

        script = (
            Path(__file__).resolve().parent
            / "cross_platform_shuffler.py"
        )

        if not script.is_file():
            return "ERROR: Cross-platform Shuffler not found."

        result = subprocess.run(
            [sys.executable, str(script), str(directory)],
            capture_output=True,
            text=True,
            encoding="utf-8",
            errors="replace",
            env={**__import__("os").environ, "PYTHONIOENCODING": "utf-8"}
        )

        output = result.stdout + result.stderr

        if result.returncode != 0:
            output += "\nERROR: File shuffling failed."

        print(output)
        return output

    except Exception as error:
        message = f"ERROR: {error}"
        print(message)
        return message


if __name__ == "__main__":
    if len(sys.argv) != 2:
        print("Usage: python run_file_shuffler.py <directory>")
        sys.exit(1)

    response = main(sys.argv[1])
    sys.exit(1 if "ERROR:" in response else 0)
