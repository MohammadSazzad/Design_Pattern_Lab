# Changes and Refactor Summary

This file documents the automated refactors and additions I made to the project during the review session.

## What I changed

1. Calculator (strategy via enums)
   	File: `src/simplejavacalculator/Calculator.java`

   	Problem: The calculator used long if/else chains to dispatch operations (conditional complexity). This made the code harder to extend and maintain.

	Change: Replaced the conditional chains with enum-based strategies. Each `BiOperatorModes` and `MonoOperatorModes` enum constant now implements an `apply(...)` method containing the operation logic. The `calculateBiImpl()` and `calculateMono(...)` methods delegate to the enum strategies.
	Benefit: Easier to add new operations (add a new enum constant), logic for each operation is colocated with its name, and the classes are simpler and easier to test.

2. BufferedImage resource handling
	File: `src/simplejavacalculator/BufferedImageCustom.java`

	Problem: `getResourceAsStream` returned an `InputStream` that was not closed, which risks leaking resources.

	Change: Use try-with-resources to ensure the `InputStream` is closed after reading the image.
	Benefit: Prevents resource leaks and is robust across multiple invocations.

3. Documentation file added
	File: `Code_Smells.md` (already added earlier) — contains identified code smells and suggested fixes.
	File: `Violated_Design_Pattern_And_Fixed.md` (this file) — summarizes the refactors and how to build/run tests.
	File: `New_Feature.md` (I will add it later while adding new feature)  — Will Explain how i add new feature in this project.


## Notes

	I preserved existing behavior where possible. I did change `throw new Error()` to throw more informative exceptions (`IllegalStateException`) in the refactor paths; this is intended to be safer and clearer.

	The UI still contains some smells (long method, silent exception catches). If you'd like, I can next extract a `CalculatorController` (move parse/dispatch logic out of `UI`) to follow MVC and make `UI` a pure view. That will make `UI` far easier to test.

	I extracted a `CalculatorController` and moved the UI action handling into it so the project now follows a simple MVC separation:
	- New file: `src/simplejavacalculator/CalculatorController.java` — handles button actions and delegates to `Calculator` and `UI`.
	- `src/simplejavacalculator/UI.java` — no longer implements ActionListener; it exposes small helper methods (`setActionListener`, `appendText`, `getText`, `getCalculator`, `selectAllText`, `parsetoBinary`) to support the controller.
	- `src/simplejavacalculator/SimpleJavaCalculator.java` — now creates the `CalculatorController` after initializing the UI.

	This reduces the responsibilities of `UI` (view-only) and centralizes interaction logic in a controller.
