package com.ssnagin.math;

import java.util.Map;

public class Functions {

    /* f(x) = 0.4x^4 - (x - 0.1)^2 + 0.2 */
    public static final Func1D FUNC_G1 = new Func1D() {
        @Override
        public double apply(double x) {
            return 0.4 * Math.pow(x, 4) - Math.pow(x - 0.1, 2) + 0.2;
        }
        @Override
        public double derivative(double x) {
            // f'(x) = 1.6x^3 - 2(x - 0.1) = 1.6x^3 - 2x + 0.2
            return 1.6 * Math.pow(x, 3) - 2 * x + 0.2;
        }
        @Override
        public double secondDerivative(double x) {
            // f''(x) = 4.8x^2 - 2
            return 4.8 * Math.pow(x, 2) - 2;
        }
        @Override
        public String description() {
            return "0.4x^2 - (x - 0.1)^2 + 0.2";
        }
    };

    /* f(x) = e^x + 4x^2 - 22.8x */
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
            return "e^x + 4x^2 - 22.8x";
        }
    };

    /* f(x) = sin(x^2) + 0.3x */
    public static final Func1D FUNC_G3 = new Func1D() {
        @Override
        public double apply(double x) {
            return Math.sin(Math.pow(x, 2)) + 0.3 * x;
        }
        @Override
        public double derivative(double x) {
            //  d/dx[sin(x^2)] = cos(x^2) * 2x
            return 2 * x * Math.cos(Math.pow(x, 2)) + 0.3;
        }
        @Override
        public double secondDerivative(double x) {
            // d/dx[2x*cos(x^2) + 0.3] = 2*cos(x^2) - 4x^2*sin(x^2)
            return 2 * Math.cos(Math.pow(x, 2)) - 4 * Math.pow(x, 2) * Math.sin(Math.pow(x, 2));
        }
        @Override
        public String description() {
            return "sin(x^2) + 0.3x";
        }
    };

    public static final Map<String, Func1D> EQUATIONS = Map.of(
            "g1", FUNC_G1,
            "g2", FUNC_G2,
            "g3", FUNC_G3
    );

    /* f(x, y) = 0.5x^2 + 2y^2 - 1 */
    /* f(x) = e^x - 1 */
    public static final Func2D FUNC_S1 = new Func2D() {
        @Override
        public String name() {
            return "s1";
        }

        @Override
        public double phiSysX(double x, double y) {
            return Math.log(y + 1);
        }

        @Override
        public double phiSysY(double x, double y) {
            return Math.sqrt(0.5 - 0.25 * x*x);
        }

        @Override
        public double fSys1(double x, double y) {
            return 0.5 * x*x + 2 * y*y - 1;
        }

        @Override
        public double fSys2(double x, double y) {
            return y - Math.exp(x) + 1;
        }

        @Override public double df1dx(double x, double y) { return x; }
        @Override public double df1dy(double x, double y) { return 4 * y; }
        @Override public double df2dx(double x, double y) { return -Math.exp(x); }
        @Override public double df2dy(double x, double y) { return 1.0; }
    };

    public static final Func2D FUNC_S2 = new Func2D() {
        @Override
        public double phiSysX(double x, double y) {
            return Math.cbrt(1 - y * y);
        }

        @Override
        public double phiSysY(double x, double y) {
            // y = sin(2x) + cos(10x)
            return Math.sin(2 * x) + Math.cos(10 * x);
        }

        @Override
        public double fSys1(double x, double y) {
            // y - sin(2x) - cos(10x) = 0
            return y - Math.sin(2 * x) - Math.cos(10 * x);
        }

        @Override
        public double fSys2(double x, double y) {
            // x³ + y² - 1 = 0
            return x * x * x + y * y - 1;
        }

        @Override
        public String name() {
            return "s2";
        }

        @Override public double df1dx(double x, double y) { return -2 * Math.cos(2 * x) + 10 * Math.sin(10 * x); }
        @Override public double df1dy(double x, double y) { return 1.0; }
        @Override public double df2dx(double x, double y) { return 3 * x * x; }
        @Override public double df2dy(double x, double y) { return 2 * y; }
    };

    public static final Func2D FUNC_S3 = new Func2D() {
        @Override
        public double phiSysX(double x, double y) {
            // x = cos(3y)
            return Math.cos(3 * y);
        }

        @Override
        public double phiSysY(double x, double y) {
            // y = sin(2x)
            return Math.sin(2 * x);
        }

        @Override
        public double fSys1(double x, double y) {
            // y - sin(2x) = 0
            return y - Math.sin(2 * x);
        }

        @Override
        public double fSys2(double x, double y) {
            // x - cos(3y) = 0
            return x - Math.cos(3 * y);
        }

        @Override
        public String name() {
            return "s3";
        }

        @Override public double df1dx(double x, double y) { return -2 * Math.cos(2 * x); }
        @Override public double df1dy(double x, double y) { return 1.0; }
        @Override public double df2dx(double x, double y) { return 1.0; }
        @Override public double df2dy(double x, double y) { return 3 * Math.sin(3 * y); }
    };

    public static final Map<String, Func2D> SYS_EQUATIONS = Map.of(
        "s1", FUNC_S1,
        "s2", FUNC_S2,
        "s3", FUNC_S3
    );

    /*
     * sin(y) + 2x = 2  =>  x = phi_1(x,y) = 1 - 0.5*sin(y)
     * y + cos(x-1) = 0.7 => y = phi_2(x,y) = 0.7 - cos(x-1)
    */

    public static double phiSysX(double x, double y) { return 1.0 - 0.5 * Math.sin(y); }
    public static double phiSysY(double x, double y) { return 0.7 - Math.cos(x - 1.0); }
    public static double fSys1(double x, double y) { return Math.sin(y) + 2 * x - 2.0; }
    public static double fSys2(double x, double y) { return y + Math.cos(x - 1.0) - 0.7; }
}