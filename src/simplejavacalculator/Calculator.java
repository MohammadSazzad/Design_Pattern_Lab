/**
 * @name        Simple Java Calculator
 * @package     ph.calculator
 * @file        Main.java
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 */

package simplejavacalculator;

import static java.lang.Double.NaN;
import static java.lang.Math.log;
import static java.lang.Math.log10;
import static java.lang.Math.pow;

import java.util.ArrayList;
import java.util.List;

public class Calculator {

    /**
     * Bi-operand operations implemented as enum strategy constants.
     * This replaces the long if-chain with enum-driven behavior.
     */
    public enum BiOperatorModes {
        normal {
            @Override
            Double apply(Double a, Double b) {
                return b;
            }
        },
        add {
            @Override
            Double apply(Double a, Double b) {
                if (b != 0) {
                    return a + b;
                }
                return a;
            }
        },
        minus {
            @Override
            Double apply(Double a, Double b) {
                return a - b;
            }
        },
        multiply {
            @Override
            Double apply(Double a, Double b) {
                return a * b;
            }
        },
        divide {
            @Override
            Double apply(Double a, Double b) {
                return a / b;
            }
        },
        xpowerofy {
            @Override
            Double apply(Double a, Double b) {
                return pow(a, b);
            }
        };

        abstract Double apply(Double a, Double b);
    }

    /**
     * Mono-operand operations implemented as enum strategy constants.
     */
    public enum MonoOperatorModes {
        square {
            @Override
            Double apply(Double n) { return n * n; }
        },
        squareRoot {
            @Override
            Double apply(Double n) { return Math.sqrt(n); }
        },
        oneDividedBy {
            @Override
            Double apply(Double n) { return 1 / n; }
        },
        cos {
            @Override
            Double apply(Double n) { return Math.cos(Math.toRadians(n)); }
        },
        sin {
            @Override
            Double apply(Double n) { return Math.sin(Math.toRadians(n)); }
        },
        tan {
            @Override
            Double apply(Double n) {
                if (n == 0 || n % 180 == 0 ) {
                    return 0.0;
                }
                if (n % 90 == 0.0 && n % 180 != 0.0) {
                    return NaN;
                }

                return Math.tan(Math.toRadians(n));
            }
        },
        log {
            @Override
            Double apply(Double n) { return log10(n); }
        },
        ln {
            @Override
            Double apply(Double n) { return log(n); }
        },
        rate {
            @Override
            Double apply(Double n) { return n / 100; }
        },
        abs{
            @Override
            Double apply(Double n) { return Math.abs(n); }
        };

        abstract Double apply(Double n);
    }

    private Double num1, num2;
    private BiOperatorModes mode = BiOperatorModes.normal;
    private final List<CalculationListener> listeners = new ArrayList<>();

    public void addCalculationListener(CalculationListener l) { listeners.add(l); }
    public void removeCalculationListener(CalculationListener l) { listeners.remove(l); }

    private void notifyListeners(String entry) {
        for (CalculationListener l : listeners) {
            try {
                l.onCalculation(entry);
            } catch (Exception ex) {
                // listener errors shouldn't break calculator
                System.err.println("Listener error: " + ex.getMessage());
            }
        }
    }

    private Double calculateBiImpl() {

        if (mode == null) {
            throw new IllegalStateException("Operator mode is null");
        }

        return mode.apply(num1, num2);
    }

    public Double calculateBi(BiOperatorModes newMode, Double num) {
        if (mode.equals(BiOperatorModes.normal)) {
            num2 = 0.0;
            num1 = num;
            mode = newMode;
            return NaN;
        } else {
            num2 = num;

            Double a = num1;
            Double b = num2;
            Double result = calculateBiImpl();
            num1 = result;
            /
            String entry = String.format("%s %s %s = %s", a, mode.name(), b, result);
            notifyListeners(entry);
            mode = newMode;
            return num1;
        }
    }

    public Double calculateEqual(Double num) {
        return calculateBi(BiOperatorModes.normal, num);
    }

    public Double reset() {
        num2 = 0.0;
        num1 = 0.0;
        mode = BiOperatorModes.normal;
        notifyListeners("reset");
        return NaN;
    }

    
    public Double calculateMono(MonoOperatorModes newMode, Double num) {
        if (newMode == null) {
            throw new IllegalStateException("Mono operator mode is null");
        }
        Double result = newMode.apply(num);
        // notify listeners
        String entry = String.format("%s(%s) = %s", newMode.name(), num, result);
        notifyListeners(entry);
        return result;
    }

}

