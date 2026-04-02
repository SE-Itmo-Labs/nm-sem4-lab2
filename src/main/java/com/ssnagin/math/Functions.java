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

    /** g1: f(x) = 0.4x⁴ - (x - 0.1)² + 0.2 */
    public static final Func1D FUNC_G1 = new Func1D() {
        @Override
        public double apply(double x) {
            return 0.4 * Math.pow(x, 4) - Math.pow(x - 0.1, 2) + 0.2;
        }
        @Override
        public double derivative(double x) {
            // f'(x) = 1.6x³ - 2(x - 0.1) = 1.6x³ - 2x + 0.2
            return 1.6 * Math.pow(x, 3) - 2 * x + 0.2;
        }
        @Override
        public double secondDerivative(double x) {
            // f''(x) = 4.8x² - 2
            return 4.8 * Math.pow(x, 2) - 2;
        }
        @Override
        public String description() {
            return "0.4x⁴ - (x - 0.1)² + 0.2";
        }
    };

    /** g2: f(x) = e^x + 4x² - 22.8x */
    public static final Func1D FUNC_G2 = new Func1D() {
        @Override
        public double apply(double x) {
            return Math.exp(x) + 4 * Math.pow(x, 2) - 22.8 * x;
        }
        @Override
        public double derivative(double x) {
            return Math.exp(x) + 8 * x - 22.8;
        }
        @Override
        public double secondDerivative(double x) {
            return Math.exp(x) + 8;
        }
        @Override
        public String description() {
            return "e^x + 4x² - 22.8x";
        }
    };

    /** g3: f(x) = sin(x²) + 0.3x */
    public static final Func1D FUNC_G3 = new Func1D() {
        @Override
        public double apply(double x) {
            return Math.sin(Math.pow(x, 2)) + 0.3 * x;
        }
        @Override
        public double derivative(double x) {
            // цепное правило: d/dx[sin(x²)] = cos(x²) * 2x
            return 2 * x * Math.cos(Math.pow(x, 2)) + 0.3;
        }
        @Override
        public double secondDerivative(double x) {
            // d/dx[2x*cos(x²) + 0.3] = 2*cos(x²) - 4x²*sin(x²)
            return 2 * Math.cos(Math.pow(x, 2)) - 4 * Math.pow(x, 2) * Math.sin(Math.pow(x, 2));
        }
        @Override
        public String description() {
            return "sin(x²) + 0.3x";
        }
    };

    /** Маппинг ID -> Функция (соответствует frontend functions.config.js) */
    public static final Map<String, Func1D> EQUATIONS = Map.of(
            "g1", FUNC_G1,
            "g2", FUNC_G2,
            "g3", FUNC_G3
    );

    /**
     * Система уравнений (оставляем вариант 13 из методички, если нужна):
     * sin(y) + 2x = 2  =>  x = φ1(x,y) = 1 - 0.5*sin(y)
     * y + cos(x-1) = 0.7 => y = φ2(x,y) = 0.7 - cos(x-1)
     */
    public static double phiSysX(double x, double y) { return 1.0 - 0.5 * Math.sin(y); }
    public static double phiSysY(double x, double y) { return 0.7 - Math.cos(x - 1.0); }
    public static double fSys1(double x, double y) { return Math.sin(y) + 2 * x - 2.0; }
    public static double fSys2(double x, double y) { return y + Math.cos(x - 1.0) - 0.7; }
}