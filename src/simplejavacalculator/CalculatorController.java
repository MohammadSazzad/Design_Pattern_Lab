package simplejavacalculator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorController implements ActionListener {
    private final UI ui;
    private final Calculator calc;
    private final CalculationHistory history;

    public CalculatorController(UI ui, Calculator calc) {
        this.ui = ui;
        this.calc = calc;
        this.history = new CalculationHistory();
        this.calc.addCalculationListener(this.history);
        this.ui.setActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if ("Hist".equals(cmd)) {
            ui.showText(history.getHistoryString());
            ui.selectAllText();
            return;
        }

        if (cmd != null && cmd.matches("^[0-9]$")) {
            ui.appendText(cmd);
            return;
        }

        Double checkNum = null;
        try {
            checkNum = Double.parseDouble(ui.getText());
        } catch (NumberFormatException ex) {
            checkNum = null;
        }

        if (checkNum != null || "C".equals(cmd)) {
            switch (cmd) {
                case "+":
                    ui.writer(calc.calculateBi(Calculator.BiOperatorModes.add, ui.reader()));
                    ui.appendText("+");
                    break;
                case "-":
                    ui.writer(calc.calculateBi(Calculator.BiOperatorModes.minus, ui.reader()));
                    ui.appendText("-");
                    break;
                case "*":
                    ui.writer(calc.calculateBi(Calculator.BiOperatorModes.multiply, ui.reader()));
                    ui.appendText("*");
                    break;
                case "/":
                    ui.writer(calc.calculateBi(Calculator.BiOperatorModes.divide, ui.reader()));
                    ui.appendText("/");
                    break;
                case "x^y":
                    ui.writer(calc.calculateBi(Calculator.BiOperatorModes.xpowerofy, ui.reader()));
                    break;
                case "x*x":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.square, ui.reader()));
                    break;
                case "sqrt":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.squareRoot, ui.reader()));
                    break;
                case "1/x":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.oneDividedBy, ui.reader()));
                    break;
                case "Cos":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.cos, ui.reader()));
                    break;
                case "Sin":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.sin, ui.reader()));
                    break;
                case "Tan":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.tan, ui.reader()));
                    break;
                case "log10(x)":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.log, ui.reader()));
                    break;
                case "ln":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.ln, ui.reader()));
                    break;
                case "x%":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.rate, ui.reader()));
                    break;
                case "abs(x)":
                    ui.writer(calc.calculateMono(Calculator.MonoOperatorModes.abs, ui.reader()));
                    break;
                case "=":
                    ui.writer(calc.calculateEqual(ui.reader()));
                    break;
                case "C":
                    ui.writer(calc.reset());
                    break;
                case "Bin":
                    ui.parsetoBinary();
                    break;
                default:
                    // unknown command - ignore
            }
        }

        ui.selectAllText();
    }
}
