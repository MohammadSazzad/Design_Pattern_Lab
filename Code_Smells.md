# Code Smells Found in Simple-Java-Calculator

Below are several code smells I found in the codebase, each with the class/method, the kind of smell, why it's an issue, and a brief suggested fix.


1) Location: `simplejavacalculator.UI` — method: `actionPerformed(ActionEvent e)` (and the `UI` class in general)

    Smell: Long Method / God Object / Large Class
    
    Why it's a problem: `actionPerformed` is very long and handles many responsibilities: parsing input, routing button actions, updating the UI, and invoking calculator logic. The `UI` class also contains many UI component fields and procedural wiring. This makes the class hard to read, hard to test, and fragile to change (violates Single Responsibility Principle).

    Suggested fix: Extract responsibilities: create a controller class to handle user actions, move calculation triggering and input parsing to small helper methods or a separate `CalculatorController`. Reduce the number of fields by grouping related buttons into small components or arrays and build helper methods to wire them.


2) Location: `simplejavacalculator.Calculator` — methods: `calculateBiImpl()`, `calculateBi(...)`, `calculateMono(...)`

    Smell: Conditional Complexity / Switch-Like if-chain / Violates Open/Closed

    Why it's a problem: These methods contain long if-chains over enums to pick behavior. Every time a new operation is added the class must be edited; logic is spread among many conditionals which becomes error-prone and hard to unit-test in isolation.

    Suggested fix: Replace the huge conditional chains with a more extensible design: use the enum to map to strategy objects or functions (for example, store a Map<BiOperatorModes, BiFunction<Double,Double,Double>> and Map<MonoOperatorModes, Function<Double,Double>> or implement an enum with an abstract method), or use switch expressions (Java 14+) to make intent clearer. Also centralize numeric validation (e.g., divide-by-zero checks) so behavior is consistent.


3) Location: `simplejavacalculator.UI` — method: `actionPerformed(ActionEvent e)` and `parsetoBinary()`

    Smell: Swallowed exceptions / Silent catch blocks

    Why it's a problem: There is an empty catch for `NumberFormatException` when parsing the text area (the catch block does nothing). Also `parsetoBinary()` prints to `System.err` when parsing fails, instead of surfacing a friendly message in the UI. Swallowing exceptions hides errors and makes debugging difficult.

    Suggested fix: At minimum, log or show user-friendly error messages (e.g., show a dialog or set the text area to an error message). Avoid empty catch blocks; handle exceptions explicitly or rethrow wrapped exceptions. Prefer a small utility method to parse input that returns Optional<Double> or throws a documented exception.


4) Location: `simplejavacalculator.BufferedImageCustom` — method: `imageReturn()`

    Smell: Resource leak / Missing try-with-resources

    Why it's a problem: The method obtains an `InputStream` via `getResourceAsStream` but never closes it. This can leak resources. Also the class is package-private and named oddly.

    Suggested fix: Use try-with-resources to guarantee the `InputStream` is closed. Consider renaming the class to something like `ImageLoader` and make the method static or move to a utility if appropriate.


5) Location: `simplejavacalculator.Calculator` — choice of numeric handling

    Smell: Fragile floating-point comparisons and inconsistent units

    Why it's a problem: The `Calculator` methods mix degree-based trig conversions with callers that occasionally pass radians (see unit confusion in tests vs UI) and use modulus operations on `double` (e.g., `num % 180 == 0`). Floating-point equality and modulus on doubles is fragile and may produce surprising results.

    Suggested fix: Adopt a consistent unit convention (document whether trig inputs are degrees or radians). Avoid equality / modulus checks on doubles — use a tolerance for equality. Document behavior and validate inputs.



