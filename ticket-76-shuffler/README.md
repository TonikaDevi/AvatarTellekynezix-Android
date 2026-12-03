\# Ticket #76 - Multi-Platform Support for the File Shuffler



\## Author Information



\- Student: Tonika Devi Avanigadda

\- Course: SE 640 - Foundations of Software Engineering

\- Instructor: Dr. Adriano Cavalcanti

\- University: St. Cloud State University

\- Semester: Fall 2026

\- Engineering Ticket: #76

\- Project: Avatar Tellekynezix



\## 1. Project Overview



This implementation extends the Avatar File Shuffler to support

Windows, Linux, and macOS.



The previous implementation depended on shell scripts and

platform-specific commands. These dependencies created portability

challenges when executing the Shuffler on different operating systems.



The updated implementation uses Python for file conversion,

directory processing, file randomization, timestamp modification,

and automatic operating system detection.



\## 2. Project Objectives



\- Support Windows, Linux, and macOS.

\- Automatically detect the operating system.

\- Reduce dependencies on platform-specific shell commands.

\- Preserve numerical data during file processing.

\- Support TXT-to-CSV conversion.

\- Flatten nested category directories.

\- Randomize file names and modification timestamps.

\- Improve file path and URL handling.

\- Integrate the updated launcher with the existing Avatar interface.

\- Validate functionality through automated cross-platform testing.



\## 3. Technologies Used



| Technology | Purpose |

|---|---|

| Python 3.11 | Cross-platform implementation |

| Pandas | TXT-to-CSV conversion and CSV processing |

| Pathlib | Platform-independent file paths |

| PySide6 | Graphical user interface integration |

| QML | User interface |

| Unittest | Automated software testing |

| Git | Version control |

| GitHub Actions | Cross-platform continuous integration |



\## 4. Supported Operating Systems



| Operating System | Detection Value | Validation |

|---|---|---|

| Windows | Windows | Passed |

| Linux | Linux | Passed |

| macOS | Darwin | Passed |



The application automatically identifies the operating system

using Python's platform.system() function.



The core implementation uses the same Python processing logic

across all three supported operating systems.



\## 5. Project Structure



```text

ticket-76-shuffler/

&#x20;   README.md

&#x20;   FileShuffler.qml

&#x20;   shuffler\_api.py

&#x20;   file-shuffler/

&#x20;       cross\_platform\_shuffler.py

&#x20;       run\_file\_shuffler.py

&#x20;       file-shuffler-gui.py

&#x20;       main.qml

&#x20;       tests/

&#x20;           test\_cross\_platform\_shuffler.py



.github/

&#x20;   workflows/

&#x20;       shuffler-cross-platform.yml

```



The Ticket #76 implementation is maintained separately from the

existing Android application to avoid interfering with previous

Android development and release workflows.



\## 6. Implementation Details



\### 6.1 Cross-Platform Shuffler



File: file-shuffler/cross\_platform\_shuffler.py



This module provides the main processing functionality.



Responsibilities:



\- Detect the current operating system.

\- Validate the selected directory.

\- Identify supported movement categories.

\- Convert TXT files into CSV files.

\- Flatten nested category directories.

\- Randomize file ordering and numerical file names.

\- Modify file timestamps.

\- Report processing results.

\- Handle invalid input directories.



\### 6.2 Cross-Platform Launcher



File: file-shuffler/run\_file\_shuffler.py



The launcher executes the Python-based Shuffler using the current

Python interpreter.



It supports native directory paths and file URLs, including

directory names containing spaces.



The launcher captures processing output and reports execution

failures.



\### 6.3 Standalone Graphical Interface



File: file-shuffler/file-shuffler-gui.py



The standalone graphical interface allows users to select a CSV

file and generate a new CSV file with randomized row ordering.



The original CSV file remains unchanged during this standalone

CSV operation.



\### 6.4 Avatar Integration



Files:



\- FileShuffler.qml

\- shuffler\_api.py



The existing Avatar interface was updated to use the new

cross-platform launcher.



The interface evaluates the processing output before marking

the shuffling operation as successful.



The integration files require the original Avatar desktop

application and its associated modules for full execution.



\## 7. Installation Instructions



Install Python 3.11 or a compatible Python version.



Clone the repository:



```bash

git clone https://github.com/TonikaDevi/AvatarTellekynezix-Android.git

```



Navigate to the implementation directory:



```bash

cd AvatarTellekynezix-Android/ticket-76-shuffler

```



Install the core dependency:



```bash

python -m pip install pandas

```



For standalone graphical interface support, install PySide6:



```bash

python -m pip install PySide6

```



On Linux or macOS, use python3 instead of python if required

by the local Python installation.



\## 8. Execution Instructions



\### 8.1 Command-Line Execution



Run the following command from the ticket-76-shuffler directory:



```bash

python file-shuffler/run\_file\_shuffler.py "PATH\_TO\_DATASET"

```



Replace PATH\_TO\_DATASET with the actual dataset directory.



Example dataset structure:



```text

dataset/

&#x20;   forward/

&#x20;       session1/

&#x20;           sample\_1.txt

&#x20;           sample\_2.txt

&#x20;   left/

&#x20;       session1/

&#x20;           sample\_1.txt

&#x20;           sample\_2.txt

&#x20;   right/

&#x20;       session1/

&#x20;           sample\_1.txt

&#x20;           sample\_2.txt

```



The Shuffler processes the selected directory in place.



IMPORTANT: Always create a backup of the original dataset

before running the directory Shuffler. TXT conversion removes

the original TXT files after writing CSV output, and shuffling

changes file names, locations, and timestamps.



\### 8.2 Standalone Graphical Interface



Execute:



```bash

python file-shuffler/file-shuffler-gui.py

```



Select a CSV file using the graphical interface.



The application generates a new file with the suffix

\_shuffled.csv.



\## 9. Automated Testing



The automated test suite contains 12 tests.



Execute:



```bash

python -m unittest discover -s file-shuffler/tests -v

```



| Test | Functionality |

|---|---|

| 01 | Operating system detection |

| 02 | TXT-to-CSV conversion |

| 03 | File count preservation |

| 04 | Directory flattening |

| 05 | Numerical file naming |

| 06 | Numerical data integrity |

| 07 | Timestamp randomization range |

| 08 | Repeated shuffling |

| 09 | Invalid directory handling |

| 10 | Missing category handling |

| 11 | File URL handling |

| 12 | Launcher integration |



The tests automatically create temporary synthetic datasets.

They do not require original brainwave recordings.



\## 10. Local Testing Results



| Measurement | Result |

|---|---|

| Local operating system | Windows |

| Automated tests executed | 12 |

| Automated tests passed | 12 |

| Automated tests failed | 0 |

| Initial execution time | 2.359 seconds |

| Execution time after repository transfer | 2.762 seconds |

| Manual regression rounds | 5 |

| Files preserved per regression round | 15 |

| Category integrity tests passed | 3 |

| Numerical values verified | 90 |



The repeated shuffling experiment preserved all 15 files

across five consecutive processing rounds.



Numerical data integrity was verified across the forward,

left, and right categories.



\## 11. GitHub Actions Continuous Integration



Workflow:



.github/workflows/shuffler-cross-platform.yml



The workflow executes the automated test suite on three

independent GitHub-hosted operating system runners.



| Runner | Tests Passed | Job Duration |

|---|---:|---:|

| windows-latest | 12/12 | 40 seconds |

| ubuntu-latest | 12/12 | 17 seconds |

| macos-latest | 12/12 | 18 seconds |

| Total | 36/36 | 42-second overall workflow |



All three jobs completed successfully.



Overall CI success rate: 100%.



The total workflow duration is shorter than the combined

individual job durations because the jobs execute in parallel.



\## 12. Existing Android Regression Validation



The existing Android CI pipeline was also executed following

the addition of Ticket #76.



| Measurement | Result |

|---|---|

| Android CI run | #8 |

| Status | Successful |

| Duration | 2 minutes 2 seconds |



This confirms that the existing Android CI checks continued

to pass after adding the separate Shuffler implementation.



\## 13. Limitations and Maintenance Considerations



\- Cross-platform CI validates the core Shuffler and launcher.

\- The standalone graphical interface was manually tested

&#x20; on Windows.

\- Full desktop graphical interface execution was not

&#x20; validated on Linux and macOS.

\- Full Avatar integration requires the original desktop

&#x20; application and its dependencies.

\- The directory Shuffler modifies files in place.

\- An earlier temporary-directory experiment showed an

&#x20; unexplained reduction in file count. This was not

&#x20; reproduced during subsequent regression testing.

\- File randomization does not guarantee complete

&#x20; anonymization of sensitive information.

\- The workflow reported three non-fatal Node.js deprecation

&#x20; warnings associated with GitHub Actions dependencies.

\- A macOS runner capacity notice was also reported.

\- None of these CI warnings caused workflow failure.



Future improvements may include transactional file processing,

additional filesystem edge-case testing, dependency updates,

and automated graphical interface testing.



\## 14. Repository and Implementation Evidence



Submission repository:



https://github.com/TonikaDevi/AvatarTellekynezix-Android



Implementation directory:



https://github.com/TonikaDevi/AvatarTellekynezix-Android/tree/main/ticket-76-shuffler



Implementation commit:



8afadc7



Successful cross-platform workflow:



https://github.com/TonikaDevi/AvatarTellekynezix-Android/actions/runs/47001680582



Original Avatar engineering ticket:



https://github.com/3C-SCSU/Avatar/issues/76



\## 15. Conclusion



Ticket #76 introduces a Python-based File Shuffler that

supports Windows, Linux, and macOS without relying on

platform-specific shell commands in the updated launcher.



The implementation successfully completed 12 local automated

tests and 36 cross-platform CI test executions.



The results demonstrate successful operating system detection,

file conversion, directory processing, numerical data

preservation, and launcher execution across the three

tested operating systems.



The existing Android CI pipeline also remained successful.



\## 16. References



GitHub. (n.d.). GitHub Actions documentation.

https://docs.github.com/en/actions



Python Software Foundation. (n.d.). pathlib — Object-oriented

filesystem paths.

https://docs.python.org/3/library/pathlib.html



Python Software Foundation. (n.d.). unittest — Unit testing

framework.

https://docs.python.org/3/library/unittest.html



The pandas development team. (n.d.). pandas documentation.

https://pandas.pydata.org/docs/



The Qt Company. (n.d.). Qt for Python documentation.

https://doc.qt.io/qtforpython-6/



3C-SCSU. (n.d.). Add multi-platform support for the Shuffler

\[GitHub issue #76].

https://github.com/3C-SCSU/Avatar/issues/76



\## 17. Acknowledgments



This implementation extends the original Avatar File Shuffler

and acknowledges the contributions of the original developers,

including Brady Theisen and Arsalan.



Cross-platform implementation, integration, testing, and

documentation for Ticket #76 were completed by

Tonika Devi Avanigadda as part of SE 640.

