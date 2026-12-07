# SCOREQUIZ — Academic Grade & Pass Status Utility

**SCOREQUIZ** is a native Android utility application developed in Kotlin using Material Design 3 principles for **ICT602 (Mobile Technology and Development)**. Designed specifically for university and college students, the app calculates assessment percentages, assigns letter grades, and immediately evaluates pass/fail eligibility based on subject category thresholds and attendance bonuses.

> **Academic Disclaimer:** All percentage, letter grade, and pass/fail calculations follow standard university grading benchmarks (**Core ≥ 50%**, **Elective ≥ 40%**). This utility does not account for institutional grade curves or weighted final examination carry-marks and should be used strictly as an academic self-assessment guide.

---

## Table of Contents
1. [Problem Statement & Target User](#problem-statement--target-user)
2. [Key Features & Technical Architecture](#key-features--technical-architecture)
3. [Calculation Formula & Processing Rules](#calculation-formula--processing-rules)
4. [Input Validation & Error Handling](#input-validation--error-handling)
5. [Project Structure](#project-structure)
6. [Setup & Installation Guide](#setup--installation-guide)
7. [Screenshots](#screenshots)
8. [Known Limitations](#known-limitations)
9. [Developer Information](#developer-information)

---

## Problem Statement & Target User
* **Target User:** University and diploma students tracking quiz, test, and assignment performance across Core and Elective courses.
* **Problem Solved:** Students frequently miscalculate their exact standing when different subjects enforce different minimum passing thresholds (e.g., Core vs. Elective courses) or offer attendance incentives. **SCOREQUIZ** automates score percentage computation, assigns letter grades, and immediately displays how many percentage points are needed to pass if a student falls short.

---

## Key Features & Technical Architecture
* **Modern Material Design 3 UI:** Styled with a clean **Primary Blue (`#1565C0`)** and **Teal (`#00897B`)** palette, custom launcher icon, and responsive `ScrollView` + `MaterialCardView` layouts adaptable across multiple screen sizes.
* **Three-Destination Navigation:** Seamless switching between **Calculator** (`CalculatorFragment`), **Saved Result** (`HistoryFragment`), and **About** (`AboutFragment`) via `BottomNavigationView`.
* **Diverse Input Widgets (5 Inputs, 4 Widget Types):**
  1. **Subject / Quiz Title:** Text `TextInputEditText` (e.g., `ICT602 Quiz 1`).
  2. **Marks Obtained:** Decimal numeric `TextInputEditText`.
  3. **Total Full Marks:** Decimal numeric `TextInputEditText` (`1` – `1000`).
  4. **Subject Category:** Interactive `RadioGroup` (`Core ≥ 50%` vs. `Elective ≥ 40%`).
  5. **Full Attendance Bonus:** Toggle `SwitchMaterial` adding a `+2%` bonus (capped at `100%`).
* **Multi-Record Local Persistence:** Saves multiple assessment records locally inside Android `SharedPreferences`, rendering each saved entry as a structured card in the **Saved Result** screen with a one-tap option to clear all history.
* **Android Share & Web Intents (`Intent.ACTION_SEND` & `Intent.ACTION_VIEW`):** Allows users to share concise result summaries via messaging apps and open the developer's GitHub profile directly from the **About** screen.

---

## Calculation Formula & Processing Rules
The application computes the final assessment percentage (with an optional `+2%` attendance bonus capped at `100%`) using:

$$\text{Percentage} = \min\left(100.0,\ \left(\frac{\text{Marks Obtained}}{\text{Total Full Marks}} \times 100\right) + \text{Bonus}\right)$$

Based on the computed percentage, SCOREQUIZ applies **letter grading** and **category-based pass/fail rules**:

| Percentage Range | Letter Grade | Academic Classification |
| :--- | :--- | :--- |
| $80.0\% - 100.0\%$ | **A** | Distinction |
| $65.0\% - 79.9\%$ | **B** | Merit |
| $50.0\% - 64.9\%$ | **C** | Pass |
| $40.0\% - 49.9\%$ | **D** | Conditional Pass |
| $< 40.0\%$ | **F** | Fail |

| Subject Category | Passing Threshold | Pass Indicator | Fail Indicator |
| :--- | :--- | :--- | :--- |
| **Core Subject** | $\ge 50.0\%$ | Green (`PASSED`) | Red (`FAILED` + exact `%` deficit needed) |
| **Elective Subject** | $\ge 40.0\%$ | Green (`PASSED`) | Red (`FAILED` + exact `%` deficit needed) |

---

## Input Validation & Error Handling
To prevent runtime crashes and invalid mathematical operations (such as division by zero or negative scores), the app enforces inline input guards:
* **Empty Subject Title:** Displays `"Please enter the subject or quiz title."`
* **Empty Marks Fields:** Displays `"Please enter the marks obtained."` or `"Please enter the total full marks."`
* **Invalid Total Marks (`<= 0` or `> 1000`):** Displays `"Total marks must be between 1 and 1000."`
* **Out-of-Range Obtained Marks (`< 0` or `> Total`):** Displays `"Obtained marks must be between 0 and [Total]."`

---

## Project Structure
```text
SCOREQUIZ/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/scorequiz/
│           │   ├── MainActivity.kt          # Hosts BottomNavigationView & Fragment switching
│           │   ├── CalculatorFragment.kt    # Score calculation, validation, Save & Share logic
│           │   ├── HistoryFragment.kt       # Retrieves & displays multiple saved result cards
│           │   └── AboutFragment.kt         # Developer profile & GitHub browser Intent
│           ├── res/
│           │   ├── layout/
│           │   │   ├── activity_main.xml
│           │   │   ├── fragment_calculator.xml
│           │   │   ├── fragment_history.xml
│           │   │   └── fragment_about.xml
│           │   ├── menu/
│           │   │   └── bottom_nav_menu.xml
│           │   └── values/
│           │       ├── colors.xml
│           │       ├── strings.xml
│           │       └── themes.xml
│           └── AndroidManifest.xml
└── README.md
```

---

## Setup & Installation Guide

### Option 1: Direct APK Installation (Android Device)
1. Download the latest release APK directly from GitHub Releases:  
   [Download SCOREQUIZ.apk (v1.0)](https://github.com/sharulasyraf812-bit/SCOREQUIZ/releases/download/v1.0/SCOREQUIZ.apk)
2. Open the downloaded `SCOREQUIZ.apk` file on your Android smartphone (**Android 7.0 / API 24 or higher**).
3. If prompted by Android security settings, enable **Allow from this source** under **Install unknown apps**, then tap **Install**.

### Option 2: Run from Source Code (Android Studio)
1. Clone this repository or extract `SCOREQUIZ.zip`:
   ```bash
   git clone https://github.com/sharulasyraf812-bit/SCOREQUIZ.git
   ```
2. Open **Android Studio**, select **Open**, and choose the `SCOREQUIZ` root folder.
3. Wait for Gradle sync and dependency resolution to finish.
4. Select a physical Android device or emulator (e.g., Pixel 8 API 34+) and click **Run (`▶`)**.

---

## Screenshots

| Dashboard (Calculator) | Saved Records (History) | Developer Profile (About) |
| :---: | :---: | :---: |
| <img width="576" height="1280" alt="photo_1_2026-12-07_23-50-42" src="https://github.com/user-attachments/assets/764a0631-6104-478a-83b8-58ca63bdcabd" />
 | <img width="576" height="1280" alt="photo_2_2026-12-07_23-50-42" src="https://github.com/user-attachments/assets/b67ca207-3a9d-4b18-9f02-45e9e01bc157" />
 | <img width="576" height="1280" alt="photo_3_2026-12-07_23-50-42" src="https://github.com/user-attachments/assets/1b61a31b-6f10-47a5-8665-4d2f69880d7a" />
 |

---

## Known Limitations
* **Fixed Grading Scale:** Uses standard 5-tier letter grading (`A`, `B`, `C`, `D`, `F`) and fixed `50%` / `40%` passing thresholds without custom course weightage settings.
* **Single-Assessment Evaluation:** Calculates individual quiz or exam percentages rather than aggregating multiple assessments into a final course carry-mark.
* **Local-Only Storage:** Saved records are stored locally via `SharedPreferences` and are cleared if the user uninstalls the app or clears app storage.

---

## Developer Information
* **Name:** Muhammad Sharul Asyraf Bin Suriami
* **Student ID:** 2025243922
* **Group:** T5CS2703B2
* **Programme:** CS270 — Bachelor of Computer Science (Hons.) Mobile Computing
* **Institution:** Universiti Teknologi MARA (UiTM)
* **GitHub Repository:** [https://github.com/sharulasyraf812-bit/SCOREQUIZ](https://github.com/sharulasyraf812-bit/SCOREQUIZ)
