# This Python file uses the following encoding: utf-8
# Updated by: Tonika Devi Avanigadda
# Course: SE 640 - Foundations of Software Engineering
# University: St. Cloud State University
# Engineering Ticket: #76
# Cross-platform CSV Shuffler GUI

import sys
from pathlib import Path
import pandas as pd

from PySide6.QtCore import QObject, Slot
from PySide6.QtGui import QGuiApplication
from PySide6.QtQml import QQmlApplicationEngine

from run_file_shuffler import strip_file_prefix


class FileShufflerGui(QObject):
    def __init__(self):
        super().__init__()

    @Slot(str)
    def shuffle_csv_file(self, file_path):
        try:
            file_path = Path(
                strip_file_prefix(file_path)
            ).expanduser().resolve()

            print("Received file path:", file_path)

            if file_path.suffix.lower() != ".csv":
                print("Not a CSV file. Ignored.")
                return

            if not file_path.is_file():
                print("ERROR: File does not exist.")
                return

            # Read the CSV file
            df = pd.read_csv(file_path)

            print("CSV file read. First few rows:")
            print(df.head())

            # Shuffle the data
            shuffled_df = df.sample(
                frac=1
            ).reset_index(drop=True)

            # Save the shuffled file
            output_path = file_path.with_name(
                file_path.stem + "_shuffled.csv"
            )

            shuffled_df.to_csv(
                output_path,
                index=False
            )

            print(f"Shuffled CSV saved at: {output_path}")

        except Exception as error:
            print("Error processing CSV:", str(error))


if __name__ == "__main__":
    app = QGuiApplication(sys.argv)
    engine = QQmlApplicationEngine()

    engine.addImportPath(
        str(Path(__file__).resolve().parent)
    )

    bindingContext = FileShufflerGui()

    engine.rootContext().setContextProperty(
        "fileShufflerGui",
        bindingContext
    )

    qml_file = Path(__file__).resolve().parent / "main.qml"

    print("Trying to load QML from:", qml_file)

    if not qml_file.exists():
        print("ERROR: main.qml not found at path:", qml_file)
        sys.exit(1)

    engine.load(str(qml_file))

    if not engine.rootObjects():
        sys.exit(-1)

    sys.exit(app.exec())
