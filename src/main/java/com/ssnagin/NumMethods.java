package com.ssnagin;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.ssnagin.dto.CalculationResponse;
import com.ssnagin.dto.IterationStep;
import com.ssnagin.dto.ResultData;
import com.ssnagin.dto.SystemSolution;
import com.ssnagin.math.Func1D;
import com.ssnagin.math.Func2D;

public class NumMethods {
    private static final int MAX_ITERATIONS = 10000;

    public static int getRootsAmount(Func1D f, double a, double b, double eps) {

        int result = 0;

        int scanSteps = 1000;
        double step = (b - a) / scanSteps;

        double prevValue = f.apply(a);

        if (prevValue == 0) {
            result++;
        }

        for (int i = 1; i <= scanSteps; i++) {
            double x = a + i * step;
            double currValue = f.apply(x);

            if (prevValue * currValue < 0) {
                result++;
            } else if (currValue == 0) {
                result++;
            }

//            System.out.println(prevValue + " " + currValue + " " + x + " ");
//            System.out.println("A: " + a + " B:" + b );

            prevValue = currValue;
        }

        return result;
    }

    public static double getMaxPhiDerivative(Func1D f, double a, double b) {
        double maxDeriv = 0.0;

        int steps = 1000;

        double step = (b - a) / steps;

        for (int i = 0; i <= steps; i++) {

            double x = a + i * step;
            double deriv = Math.abs(f.derivative(x));
            maxDeriv = Math.max(maxDeriv, deriv);
        }

        return maxDeriv;
    }

    public static CalculationResponse bisection(Func1D f, double a, double b, double eps) {

        if (b - a > 100) {
            return CalculationResponse.error("Выберите интервал по модулю не превышающий 100");
        }

        int amount = getRootsAmount(f, a, b, eps);

        if (amount != 1) {
            return CalculationResponse.error("На интервале либо корней несколько, либо их не существует вовсе: " + amount);
        }

        List<IterationStep> steps = new ArrayList<>();
        int iter = 0;
        double mid = (a + b) / 2.0;

        while ((b - a) / 2.0 > eps && iter < MAX_ITERATIONS) {
            iter++;
            mid = (a + b) / 2.0;

            double fMid = f.apply(mid);
            
            Map<String, Double> stepData = new LinkedHashMap<>();
            
            stepData.put("a", a); stepData.put("b", b); stepData.put("x_mid", mid); stepData.put("f(x)", fMid);
            steps.add(new IterationStep(iter, stepData, (b - a) / 2.0));

            if (Math.abs(fMid) < eps) {
                break;
            }

            if (f.apply(a) * fMid < 0) b = mid;

            else a = mid;
        }

        if (iter >= MAX_ITERATIONS) return CalculationResponse.error("Превышен лимит итераций.");

        ResultData data = new ResultData();
        data.setRoot(mid);
        data.setFValue(f.apply(mid));
        data.setIterationsCount(iter);
        data.setFinalError((b - a) / 2.0);
        data.setMethod("bisection");
        return CalculationResponse.success(data, steps);
    }

    public static CalculationResponse secant(Func1D f, double x0, double x1, double eps) {

        int amount = getRootsAmount(f, x0, x1, eps);

        if (amount != 1) {
            return CalculationResponse.error("На интервале либо корней несколько, либо их не существует вовсе: " + amount);
        }

        List<IterationStep> steps = new ArrayList<>();
        int iter = 0;
        double xPrev = x0, xCurr = x1;

        while (iter < MAX_ITERATIONS) {
            iter++;
            double fPrev = f.apply(xPrev);
            double fCurr = f.apply(xCurr);
            double denom = fCurr - fPrev;

            if (Math.abs(denom) < 1e-15) return CalculationResponse.error("Деление на ноль. Точки слишком близко.");

            double xNext = xCurr - fCurr * (xCurr - xPrev) / denom;
            double diff = Math.abs(xNext - xCurr);
            
            Map<String, Double> step = Map.of("x(k-1)", xPrev, "xk", xCurr, "x(k+1)", xNext, "f(x(k+1))", f.apply(xNext));
            steps.add(new IterationStep(iter, step, diff));

            xPrev = xCurr;
            xCurr = xNext;
            
            if (diff < eps) {
                break;
            }
        }

        ResultData data = new ResultData();
        data.setRoot(xCurr);
        data.setFValue(f.apply(xCurr));
        data.setIterationsCount(iter);
        data.setFinalError(Math.abs(f.apply(xCurr)));
        data.setMethod("secant");
        return CalculationResponse.success(data, steps);
    }

    public static CalculationResponse simpleIteration(Func1D f, double a, double b, double x0, double eps) {
        if (b - a > 100) {
            return CalculationResponse.error("Выберите интервал по модулю не превышающий 100");
        }
        
        int amount = getRootsAmount(f, a, b, eps);
        if (amount != 1) {
            return CalculationResponse.error("На интервале либо корней несколько, либо их не существует вовсе: " + amount);
        }

        // max|f'(x)|
        double maxFPrime = 0.0;
        int stepsScan = 1000;
        for (int i = 0; i <= stepsScan; i++) {
            double x = a + (b - a) * i / stepsScan;
            maxFPrime = Math.max(maxFPrime, Math.abs(f.derivative(x)));
        }

        if (maxFPrime < 1e-9) {
            return CalculationResponse.error("Производная f'(x) близка к нулю на интервале.");
        }

        double lambda = -Math.signum(f.derivative((a + b) / 2.0)) / maxFPrime;

        double maxPhiPrime = 0.0;
        for (int i = 0; i <= stepsScan; i++) {
            double x = a + (b - a) * i / stepsScan;
            double phiPrime = Math.abs(1 + lambda * f.derivative(x));
            maxPhiPrime = Math.max(maxPhiPrime, phiPrime);
        }

        if (maxPhiPrime >= 1.0) {
            return CalculationResponse.error(
                "Условие сходимости не выполняется: max|phi'(x)| = " + maxPhiPrime + " >= 1"
            );
        }

        List<IterationStep> steps = new ArrayList<>();
        double xCurr = x0;
        int iter = 0;

        while (iter < MAX_ITERATIONS) {
            iter++;
            double fx = f.apply(xCurr);
            double xNext = xCurr + lambda * fx;
            double diff = Math.abs(xNext - xCurr);

            Map<String, Double> step = Map.of(
                "xk", xCurr, 
                "x(k+1)", xNext, 
                "phi(xk)", xNext,
                "f(x(k+1))", f.apply(xNext)
            );

            steps.add(new IterationStep(iter, step, diff));

            if (diff < eps) {
                xCurr = xNext;
                break;
            }
            xCurr = xNext;
        }

        ResultData data = new ResultData();
        data.setRoot(xCurr);
        data.setFValue(f.apply(xCurr));
        data.setIterationsCount(iter);
        data.setFinalError(Math.abs(f.apply(xCurr)));
        data.setMethod("simple_iteration");

        return CalculationResponse.success(data, steps);
    }

    // Ньютон
    public static CalculationResponse solveSystemNewton(Func2D f, double x0, double y0, double eps) {

        List<IterationStep> steps = new ArrayList<>();
        double x = x0, y = y0;
        int iter = 0;

        while (iter < MAX_ITERATIONS) {
            iter++;
            double f1 = f.fSys1(x, y);
            double f2 = f.fSys2(x, y);

            double df1dx = f.df1dx(x, y);
            double df1dy = f.df1dy(x, y);
            double df2dx = f.df2dx(x, y);
            double df2dy = f.df2dy(x, y);

            double det = df1dx * df2dy - df1dy * df2dx;

            if (Math.abs(det) < 1e-12) {
                return CalculationResponse.error("Определитель Якобиана близок к нулю, метод расходится.");
            }

            double dx = (-f1 * df2dy + f2 * df1dy) / det;
            double dy = (-df1dx * f2 + df2dx * f1) / det;

            double xNext = x + dx;
            double yNext = y + dy;

            double maxDiff = Math.max(Math.abs(dx), Math.abs(dy));

            Map<String, Double> step = new LinkedHashMap<>();
            step.put("xk", x); 
            step.put("yk", y);
            step.put("deltaX", dx);
            step.put("deltaY", dy);
            step.put("x(k+1)", xNext);
            step.put("y(k+1)", yNext);

            steps.add(new IterationStep(iter, step, maxDiff));

            if (maxDiff < eps) {
                x = xNext; y = yNext;
                break;
            }
            x = xNext; y = yNext;
        }

        if (iter >= MAX_ITERATIONS) {
            return CalculationResponse.error("Превышен лимит итераций. Метод разошелся.");
        }

        ResultData data = new ResultData();
        data.setSolution(new SystemSolution(x, y));
        data.setIterationsCount(iter);
        data.setFinalError(Math.max(
                Math.abs(f.fSys1(x, y)),
                Math.abs(f.fSys2(x, y))
        ));
        data.setMethod("newton");
        data.setFunction(f.name());

        return CalculationResponse.success(data, steps);
    }
}