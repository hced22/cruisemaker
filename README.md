# CruiseMaker

A Java and JavaFX desktop application for booking Caribbean cruises, featuring interactive ship and deck-plan previews, real-time date validation, customizable activity add-ons, and automated trip pricing.

## Preview

### Main Booking Interface
![CruiseMaker main booking interface](screenshots/cruisemaker-main.png)

### Interactive Ship & Deck Previews
| Enlarged Ship View | Enlarged Deck Layout |
| :---: | :---: |
| ![Enlarged ship popup](screenshots/ship-preview.png) | ![Enlarged deck layout popup](screenshots/deck-layout-preview.png) |

## Features

* **Ship Selection & Interactive Previews:** Choose from four ships (*S.S. Abstraction* at $200/night, *S.S. Polymorphism* at $275/night, *S.S. Encapsulation* at $350/night, and *S.S. Inheritance* at $425/night) with dynamic exterior and deck-layout thumbnails loaded from local assets. Clicking either thumbnail opens an enlarged preview window.
* **Real-Time Date Validation:** Uses JavaFX `DatePicker` controls and `java.time.LocalDate` epoch-day arithmetic to compute trip duration and flag invalid date ranges if the arrival date precedes departure.
* **Activity Add-Ons & Party Sizing:** Supports up to 4 passengers and 5 optional excursions (Snorkeling, Rock Climbing, Kayaking, Zip Line, and Scuba Diving) at $50 per person per activity.
* **Dynamic Cost Calculation:** Computes total trip cost on submission using `(shipRate × nights × passengers) + (activities × $50 × passengers)` and displays formatted confirmation feedback alongside passenger contact entry.

## Tech Stack

* **Language:** Java (JDK 21+)
* **UI Framework:** JavaFX (`javafx.controls`, `javafx.graphics`)
* **Core APIs:** `java.time.LocalDate`, `java.io.FileInputStream`

## Prerequisites

* **Java Development Kit (JDK):** Version 21 or newer
* **JavaFX SDK:** Matching your JDK version (tested on JavaFX 26.0.1), available from [Gluon](https://gluonhq.com/products/javafx/)

## Getting Started

1. **Clone the repository**
   ```bash
   git clone [https://github.com/hced22/cruisemaker.git](https://github.com/hced22/cruisemaker.git)
   cd cruisemaker
   ```

2. **Run the application**

   Run directly from the project root (so relative paths to `images/` resolve properly), replacing the module path with your local JavaFX SDK `lib` folder:

   **Windows (PowerShell / Command Prompt):**
   ```powershell
   java --module-path "C:\Java\javafx-sdk-26.0.1\lib" --add-modules javafx.controls,javafx.graphics CruiseMaker.java
   ```

   **macOS / Linux:**
   ```bash
   java --module-path "/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.graphics CruiseMaker.java
   ```

   *Tip: On JDK 24+, add `--enable-native-access=javafx.graphics` if you want to suppress native-access warnings.*

## Project Structure

```text
cruisemaker/
├── CruiseMaker.java      # Main JavaFX application, UI layout, and booking logic
├── images/               # Ship exterior and deck layout image assets
├── screenshots/          # Application screenshots for documentation
├── .gitignore            # Excludes compiled classes, SDK binaries, and IDE metadata
└── README.md
```