# Author: Tonika Devi Avanigadda
# Course: SE 640 - Foundations of Software Engineering
# University: St. Cloud State University
# Engineering Ticket: #76
# Automated Cross-platform Shuffler Tests

import sys
import time
import platform
import tempfile
import unittest
from pathlib import Path
from collections import Counter

import pandas as pd

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from cross_platform_shuffler import detect_os, shuffle_directory
from run_file_shuffler import main, strip_file_prefix


class TestCrossPlatformShuffler(unittest.TestCase):

    def setUp(self):
        self.temp = tempfile.TemporaryDirectory(
            prefix="Avatar Shuffler Test "
        )
        self.root = Path(self.temp.name)

        self.categories = ["forward", "left", "right"]

        for category in self.categories:
            folder = self.root / category / "session1"
            folder.mkdir(parents=True)

            for i in range(1, 6):
                content = (
                    "Header 1\n"
                    "Header 2\n"
                    "Header 3\n"
                    "Header 4\n"
                    "Channel1,Channel2,Channel3\n"
                    f"{i},2.3,3.4\n"
                    "4.5,5.6,6.7\n"
                )

                (folder / f"sample_{i}.txt").write_text(
                    content, encoding="utf-8"
                )

    def tearDown(self):
        self.temp.cleanup()

    def test_01_operating_system_detection(self):
        system = detect_os()

        self.assertIn(
            system, ["Windows", "Linux", "Darwin"]
        )

        self.assertEqual(system, platform.system())

    def test_02_txt_to_csv_conversion(self):
        shuffle_directory(self.root)

        self.assertEqual(
            len(list(self.root.rglob("*.txt"))), 0
        )

        self.assertEqual(
            len(list(self.root.rglob("*.csv"))), 15
        )

    def test_03_file_count_preservation(self):
        before = len([
            p for p in self.root.rglob("*")
            if p.is_file()
        ])

        shuffle_directory(self.root)

        after = len([
            p for p in self.root.rglob("*")
            if p.is_file()
        ])

        self.assertEqual(before, 15)
        self.assertEqual(before, after)

    def test_04_directory_flattening(self):
        shuffle_directory(self.root)

        for category in self.categories:
            folder = self.root / category

            self.assertFalse(
                (folder / "session1").exists()
            )

            self.assertEqual(
                len(list(folder.glob("*.csv"))), 5
            )

    def test_05_numeric_file_names(self):
        shuffle_directory(self.root)

        expected = {
            "1.csv", "2.csv", "3.csv",
            "4.csv", "5.csv"
        }

        for category in self.categories:
            actual = {
                p.name for p in
                (self.root / category).glob("*.csv")
            }

            self.assertEqual(actual, expected)

    def test_06_data_integrity(self):
        shuffle_directory(self.root)

        expected = Counter(
            (
                (float(i), 2.3, 3.4),
                (4.5, 5.6, 6.7)
            )
            for i in range(1, 6)
        )

        for category in self.categories:
            actual = Counter()

            for file in (self.root / category).glob("*.csv"):
                data = pd.read_csv(file)

                self.assertEqual(
                    list(data.columns),
                    ["Channel1", "Channel2", "Channel3"]
                )

                self.assertEqual(data.shape, (2, 3))

                rows = tuple(
                    tuple(float(value) for value in row)
                    for row in data.to_numpy()
                )

                actual[rows] += 1

            self.assertEqual(actual, expected)

    def test_07_timestamp_randomization(self):
        start = time.time()

        shuffle_directory(self.root)

        end = time.time()

        for file in self.root.rglob("*.csv"):
            timestamp = file.stat().st_mtime

            self.assertGreaterEqual(
                timestamp, start - 864002
            )

            self.assertLessEqual(
                timestamp, end - 58
            )

    def test_08_repeated_shuffling(self):
        for round_number in range(5):
            shuffle_directory(self.root)

            self.assertEqual(
                len(list(self.root.rglob("*.csv"))),
                15,
                f"File count mismatch in round {round_number + 1}"
            )

            self.assertEqual(
                len(list(self.root.rglob("*.txt"))), 0
            )

            for category in self.categories:
                self.assertEqual(
                    len(list(
                        (self.root / category).glob("*.csv")
                    )),
                    5
                )

    def test_09_invalid_directory(self):
        invalid = self.root / "missing_directory"

        with self.assertRaises(ValueError):
            shuffle_directory(invalid)

    def test_10_no_recognized_categories(self):
        empty = self.root / "empty"
        empty.mkdir()

        with self.assertRaises(ValueError):
            shuffle_directory(empty)

    def test_11_file_url_handling(self):
        file_url = self.root.resolve().as_uri()

        decoded = Path(
            strip_file_prefix(file_url)
        ).resolve()

        self.assertEqual(decoded, self.root.resolve())

    def test_12_launcher_integration(self):
        response = main(self.root.resolve().as_uri())

        self.assertIn(
            "SUCCESS: File shuffling completed.",
            response
        )

        self.assertNotIn("ERROR:", response)

        self.assertEqual(
            len(list(self.root.rglob("*.csv"))), 15
        )


if __name__ == "__main__":
    unittest.main(verbosity=2)