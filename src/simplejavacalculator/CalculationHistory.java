package simplejavacalculator;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple history collector that implements CalculationListener.
 * Stores calculation entries in insertion order.
 */
public class CalculationHistory implements CalculationListener {
    private final List<String> entries = new ArrayList<>();

    @Override
    public void onCalculation(String entry) {
        entries.add(entry);
    }

    public String getHistoryString() {
        if (entries.isEmpty()) return "(no history)";
        StringBuilder sb = new StringBuilder();
        for (String s : entries) {
            sb.append(s).append("\n");
        }
        return sb.toString();
    }

    public void clear() {
        entries.clear();
    }
}
