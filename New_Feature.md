# New Feature: Calculation History (Observer)

What I implemented

    Feature: Calculation history collector and viewer.
    - When the user performs binary/mono operations or resets the calculator, a textual record is stored.
    - The UI has a new button labeled `Hist`. Pressing it shows the calculation history in the calculator display area.

Design pattern used

    Observer pattern (listen/notify): The `Calculator` acts as the subject and publishes calculation events. One or more listeners can register to receive calculation entries.

    Why: Observer decouples the calculator (the model) from auxiliary concerns such as history logging and presentation. New listeners (e.g., file logger, remote telemetry) can be added without changing `Calculator` logic.

Files changed / added

    Changes in existing files:
    `src/simplejavacalculator/Calculator.java`
        - Added listener registration methods (`addCalculationListener`, `removeCalculationListener`) and notification calls when operations are performed (bi-ops, mono-ops, reset).

    `src/simplejavacalculator/UI.java`
        - Added a new `Hist` button to the UI and a `showText(String)` helper method to display arbitrary text in the UI text area.

     `src/simplejavacalculator/CalculatorController.java`
        - Registers a `CalculationHistory` listener with the `Calculator` and handles the `Hist` command to show history in the view.

    New files added:
        `src/simplejavacalculator/CalculationListener.java` — interface for listeners that want calculation entries.
        `src/simplejavacalculator/CalculationHistory.java` — a simple in-memory collector implementing `CalculationListener`.

How it works (quick)

1. The `CalculatorController` creates a `CalculationHistory` instance and registers it with the `Calculator`.
2. When the user performs operations, `Calculator` builds a small textual entry (for example: `5.0 ADD 2.0 = 7.0` or `square(3.0) = 9.0`) and calls            `notifyListeners(...)`.
3. The `CalculationHistory` receives the entry and stores it.
4. When the user clicks the `Hist` button, the controller asks `CalculationHistory` for the collected entries and calls `ui.showText(historyString)` to display them.

