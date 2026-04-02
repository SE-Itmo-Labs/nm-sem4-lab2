package com.ssnagin;

import com.ssnagin.dto.*;
import com.ssnagin.math.Functions;
import java.util.*;

public class NumMethods {
    private static final int MAX_ITERATIONS = 10000;

    public static CalculationResponse bisection(Functions.Func1D f, double a, double b, double eps) {
        if (f.apply(a) * f.apply(b) > 0)
            return CalculationResponse.error("На интервале нет корня (f(a)*f(b) > 0).");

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

            if (f.apply(a) * fMid < 0) b = mid;
            else a = mid;
        }

        if (iter >= MAX_ITERATIONS) return CalculationResponse.error("Превышен лимит итераций.");

        ResultData data = new ResultData();
        data.setRoot(mid);
        data.setfValue(f.apply(mid));
        data.setIterationsCount(iter);
        data.setFinalError((b - a) / 2.0);
        data.setMethod("bisection");
        return CalculationResponse.success(data);
    }

    public static CalculationResponse newton(Functions.Func1D f, double x0, double eps) {
        List<IterationStep> steps = new ArrayList<>();
        double xCurr = x0;
        int iter = 0;

        while (iter < MAX_ITERATIONS) {
            iter++;
            double fx = f.apply(xCurr);
            double dfx = f.derivative(xCurr);

            if (Math.abs(dfx) < 1e-12) return CalculationResponse.error("Производная близка к нулю. Выберите другое начальное приближение.");

            double xNext = xCurr - fx / dfx;
            double diff = Math.abs(xNext - xCurr);
            Map<String, Double> step = Map.of("xk", xCurr, "f(xk)", fx, "f'(xk)", dfx, "x(k+1)", xNext);
            steps.add(new IterationStep(iter, step, diff));

            if (diff < eps) {
                xCurr = xNext;
                break;
            }
            xCurr = xNext;
        }

        ResultData data = new ResultData();
        data.setRoot(xCurr);
        data.setfValue(f.apply(xCurr));
        data.setIterationsCount(iter);
        data.setFinalError(Math.abs(f.apply(xCurr)));
        data.setMethod("newton");
        return CalculationResponse.success(data);
    }

    public static CalculationResponse secant(Functions.Func1D f, double x0, double x1, double eps) {
        List<IterationStep> steps = new ArrayList<>();
        int iter = 0;
        double xPrev = x0, xCurr = x1;

        while (iter < MAX_ITERATIONS) {
            iter++;
            double fPrev = f.apply(xPrev);
            double fCurr = f.apply(xCurr);
            double denom = fCurr - fPrev;

            if (Math.abs(denom) < 1e-12) return CalculationResponse.error("Деление на ноль. Точки слишком близки.");

            double xNext = xCurr - fCurr * (xCurr - xPrev) / denom;
            double diff = Math.abs(xNext - xCurr);
            Map<String, Double> step = Map.of("x(k-1)", xPrev, "xk", xCurr, "x(k+1)", xNext, "f(x(k+1))", f.apply(xNext));
            steps.add(new IterationStep(iter, step, diff));

            if (diff < eps) {
                xCurr = xNext;
                break;
            }
            xPrev = xCurr;
            xCurr = xNext;
        }

        ResultData data = new ResultData();
        data.setRoot(xCurr);
        data.setfValue(f.apply(xCurr));
        data.setIterationsCount(iter);
        data.setFinalError(Math.abs(f.apply(xCurr)));
        data.setMethod("secant");
        return CalculationResponse.success(data);
    }

    public static CalculationResponse simpleIteration(Functions.Func1D f, double a, double b, double x0, double eps) {
        // Автоматический подбор lambda = -sign(f'(mid)) / max|f'(x)| на [a,b]
        double maxDeriv = 0.0;
        int stepsScan = 1000;
        for (int i = 0; i <= stepsScan; i++) {
            double x = a + (b - a) * i / stepsScan;
            maxDeriv = Math.max(maxDeriv, Math.abs(f.derivative(x)));
        }
        if (maxDeriv < 1e-9) return CalculationResponse.error("Производная равна нулю на интервале.");
        double lambda = -Math.signum(f.derivative((a + b) / 2.0)) / maxDeriv;

        List<IterationStep> steps = new ArrayList<>();
        double xCurr = x0;
        int iter = 0;

        while (iter < MAX_ITERATIONS) {
            iter++;
            double fx = f.apply(xCurr);
            double xNext = xCurr + lambda * fx;
            double diff = Math.abs(xNext - xCurr);
            Map<String, Double> step = Map.of("xk", xCurr, "x(k+1)", xNext, "phi(xk)", xNext, "f(x(k+1))", f.apply(xNext));
            steps.add(new IterationStep(iter, step, diff));

            if (diff < eps) {
                xCurr = xNext;
                break;
            }
            xCurr = xNext;
        }

        ResultData data = new ResultData();
        data.setRoot(xCurr);
        data.setfValue(f.apply(xCurr));
        data.setIterationsCount(iter);
        data.setFinalError(Math.abs(f.apply(xCurr)));
        data.setMethod("simple_iteration");
        return CalculationResponse.success(data);
    }

    public static CalculationResponse solveSystemIter(double x0, double y0, double eps) {
        List<IterationStep> steps = new ArrayList<>();
        double x = x0, y = y0;
        int iter = 0;

        while (iter < MAX_ITERATIONS) {
            iter++;
            double xNext = Functions.phiSysX(x, y);
            double yNext = Functions.phiSysY(x, y);

            double dx = Math.abs(xNext - x);
            double dy = Math.abs(yNext - y);
            double maxDiff = Math.max(dx, dy);

            Map<String, Double> step = new LinkedHashMap<>();
            step.put("xk", x); step.put("yk", y);
            step.put("x(k+1)", xNext); step.put("y(k+1)", yNext);
            steps.add(new IterationStep(iter, step, maxDiff));

            if (maxDiff < eps) {
                x = xNext; y = yNext;
                break;
            }
            x = xNext; y = yNext;
        }

        ResultData data = new ResultData();
        data.setSolution(new SystemSolution(x, y));
        data.setIterationsCount(iter);
        data.setFinalError(Math.max(
                Math.abs(Functions.fSys1(x, y)),
                Math.abs(Functions.fSys2(x, y))
        ));
        data.setMethod("simple_iteration");
        data.setFunction("sys13");
        return CalculationResponse.success(data);
    }
}