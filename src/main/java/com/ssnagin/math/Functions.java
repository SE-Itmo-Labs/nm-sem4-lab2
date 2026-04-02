package com.ssnagin.math;

import java.util.Map;

public class Functions {

    /** Интерфейс для функции одной переменной с производными */
    public interface Func1D {
        double apply(double x);
        double derivative(double x);
        double secondDerivative(double x);
        String description();
    }

    /** Вариант 13: f(x) = x³ + 4.81x² - 17.37x + 5.38 */
    public static final Func1D VARIANT_13 = new Func1D() {
        @Override public double apply(double x) { return Math.pow(x, 3) + 4.81 * Math.pow(x, 2) - 17.37 * x + 5.38; }
        @Override public double derivative(double x) { return 3 * Math.pow(x, 2) + 9.62 * x - 17.37; }
        @Override public double secondDerivative(double x) { return 6 * x + 9.62; }
        @Override public String description() { return "x³ + 4.81x² - 17.37x + 5.38"; }
    };

    /** Дополнительные функции для фронтенда (g2, g3) */
    public static final Func1D FUNC_G2 = new Func1D() {
        @Override public double apply(double x) { return Math.exp(x) + 4 * Math.pow(x, 2) - 22.8 * x; }
        @Override public double derivative(double x) { return Math.exp(x) + 8 * x - 22.8; }
        @Override public double secondDerivative(double x) { return Math.exp(x) + 8; }
        @Override public String description() { return "e^x + 4x² - 22.8x"; }
    };

    public static final Func1D FUNC_G3 = new Func1D() {
        @Override public double apply(double x) { return Math.sin(Math.pow(x, 2)) + 0.3 * x; }
        @Override public double derivative(double x) { return 2 * x * Math.cos(Math.pow(x, 2)) + 0.3; }
        @Override public double secondDerivative(double x) { return 2 * Math.cos(Math.pow(x, 2)) - 4 * Math.pow(x, 2) * Math.sin(Math.pow(x, 2)); }
        @Override public String description() { return "sin(x²) + 0.3x"; }
    };

    /** Маппинг ID -> Функция (соответствует frontend functions.config.js) */
    public static final Map<String, Func1D> EQUATIONS = Map.of(
            "g1", VARIANT_13,
            "g2", FUNC_G2,
            "g3", FUNC_G3
    );

    /**
     * Система уравнений Вариант 13:
     * sin(y) + 2x = 2  =>  x = φ1(x,y) = 1 - 0.5*sin(y)
     * y + cos(x-1) = 0.7 => y = φ2(x,y) = 0.7 - cos(x-1)
     */
    public static double phiSysX(double x, double y) { return 1.0 - 0.5 * Math.sin(y); }
    public static double phiSysY(double x, double y) { return 0.7 - Math.cos(x - 1.0); }

    /** Проверка условий функции (для возврата в API) */
    public static double fSys1(double x, double y) { return Math.sin(y) + 2 * x - 2.0; }
    public static double fSys2(double x, double y) { return y + Math.cos(x - 1.0) - 0.7; }
}