# Author: Tonika Devi Avanigadda
# Original implementation: Brady Theisen
# Previous shell improvements: Arsalan
# Course: SE 640 - Foundations of Software Engineering
# University: St. Cloud State University
# Engineering Ticket: #76
# Cross-platform File Shuffler

import os
import platform
import random
import time
import uuid
from pathlib import Path

import pandas as pd


CATEGORIES = {
    "backward", "down", "forward", "land",
    "landing", "left", "right", "steady",
    "takeoff", "turnleft", "turnright", "up"
}

SUPPORTED_SYSTEMS = {"Windows", "Linux", "Darwin"}


def detect_os():
    system = platform.system()

    if system not in SUPPORTED_SYSTEMS:
        raise RuntimeError(f"Unsupported operating system: {system}")

    return system


def convert_txt_files(root):
    converted = 0

    for source in sorted(root.rglob("*")):
        if not source.is_file() or source.suffix.lower() != ".txt":
            continue

        destination = source.with_suffix(".csv")

        if destination.exists():
            destination = source.with_name(
                f"{source.stem}_{uuid.uuid4().hex}.csv"
            )

        data = pd.read_csv(
            source,
            sep=",",
            skiprows=4,
            on_bad_lines="skip"
        )

        with destination.open("x", encoding="utf-8", newline="") as output:
            data.to_csv(output, index=False)

        source.unlink()
        converted += 1

    return converted


def shuffle_category(category):
    files = sorted(
        path for path in category.rglob("*")
        if path.is_file() and not path.is_symlink()
    )

    temporary_files = []

    # Use unique temporary names to prevent collisions.
    for source in files:
        temporary = category / (
            f"temp_{uuid.uuid4().hex}{source.suffix}"
        )

        source.rename(temporary)
        temporary_files.append(temporary)

    # Randomize file order.
    random.shuffle(temporary_files)

    for number, source in enumerate(temporary_files, start=1):
        destination = category / f"{number}{source.suffix}"

        if destination.exists():
            raise FileExistsError(destination)

        source.rename(destination)

        # Assign a random timestamp within the last ten days.
        timestamp = time.time() - random.randint(60, 864000)

        os.utime(destination, (timestamp, timestamp))

    # Remove empty subdirectories only.
    directories = sorted(
        (path for path in category.rglob("*") if path.is_dir()),
        key=lambda path: len(path.parts),
        reverse=True
    )

    for directory in directories:
        if not directory.is_symlink() and not any(directory.iterdir()):
            directory.rmdir()

    return len(files)


def shuffle_directory(directory):
    system = detect_os()
    root = Path(directory).expanduser().resolve()

    if not root.is_dir():
        raise ValueError(f"Directory does not exist: {root}")

    if any(path.is_symlink() for path in root.rglob("*")):
        raise ValueError("Symbolic links are not supported.")

    print("Starting cross-platform File Shuffler")
    print(f"Detected OS: {system}")
    print(f"Selected directory: {root}")

    categories = [
        path for path in [root, *root.rglob("*")]
        if path.is_dir() and path.name.lower() in CATEGORIES
    ]

    if not categories:
        raise ValueError("No recognized category directories found.")

    if any(
        parent in categories
        for category in categories
        for parent in category.parents
    ):
        raise ValueError("Nested category directories are not supported.")

    converted = convert_txt_files(root)

    print(f"TXT files converted to CSV: {converted}")

    total_files = 0

    for category in categories:
        count = shuffle_category(category)
        total_files += count

        print(f"Category: {category.name}")
        print(f"Files processed: {count}")

    print("--------------------------------")
    print(f"Categories processed: {len(categories)}")
    print(f"Total files processed: {total_files}")
    print("SUCCESS: File shuffling completed.")

    return total_files


if __name__ == "__main__":
    import argparse

    parser = argparse.ArgumentParser(
        description="Cross-platform Avatar File Shuffler"
    )

    parser.add_argument("directory")
    args = parser.parse_args()

    try:
        shuffle_directory(args.directory)
    except Exception as error:
        print(f"ERROR: {error}")
        raise SystemExit(1)
