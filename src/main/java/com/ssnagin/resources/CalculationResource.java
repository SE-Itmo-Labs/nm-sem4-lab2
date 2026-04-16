package com.ssnagin.resources;

import com.ssnagin.NumMethods;
import com.ssnagin.dto.CalculationRequest;
import com.ssnagin.dto.CalculationResponse;
import com.ssnagin.dto.FunctionsListResponse;
import com.ssnagin.dto.MethodsListResponse;
import com.ssnagin.dto.ResultData;
import com.ssnagin.math.Func1D;
import com.ssnagin.math.Func2D;
import com.ssnagin.math.Functions;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/calculate")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CalculationResource {

    @POST
    public Response calculate(CalculationRequest req) {

        if (req.getFunction() == null || req.getMethod() == null)
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(CalculationResponse.error("Функция и метод обязательны"))
                    .build();

        if ("sys".equals(req.getType())) {

            if (req.getX0() == null || req.getY0() == null)
                return Response.status(Response.Status.BAD_REQUEST).entity(
                    CalculationResponse.error("Для системы нужны x0 и y0")
                ).build();

            Func2D sysFunc = Functions.SYS_EQUATIONS.get(req.getFunction());
            if (sysFunc == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity(
                    CalculationResponse.error("Неизвестная система")
                ).build();
            }
            
            CalculationResponse resp;
            if ("newton".equals(req.getMethod())) {
                resp = NumMethods.solveSystemNewton(
                    sysFunc,
                    req.getX0(), 
                    req.getY0(), 
                    req.getEpsilon() != null ? req.getEpsilon() : 1e-4
                );
            } else {
                resp = NumMethods.solveSystemIter(
                    sysFunc,
                    req.getX0(), 
                    req.getY0(), 
                    req.getEpsilon() != null ? req.getEpsilon() : 1e-4
                );
            }
            
            return buildResponse(resp);
        }

        if (req.getIntervalA() == null || req.getIntervalB() == null)

            return Response.status(
                Response.Status.BAD_REQUEST).entity(CalculationResponse.error("Нужен интервал [a, b]")
            ).build();


        if (req.getIntervalA() >= req.getIntervalB())
            return Response.status(Response.Status.BAD_REQUEST).entity(CalculationResponse.error("a должно быть < b")).build();

        Func1D func = Functions.EQUATIONS.get(req.getFunction());
        if (func == null)
            return Response.status(Response.Status.BAD_REQUEST).entity(CalculationResponse.error("Неизвестная функция")).build();

        double eps = req.getEpsilon() != null ? req.getEpsilon() : 1e-4;
        double a = req.getIntervalA();
        double b = req.getIntervalB();
        Double x0 = req.getX0();

        CalculationResponse result;
        switch (req.getMethod()) {
            case "bisection" -> result = NumMethods.bisection(func, a, b, eps);
            case "secant" -> result = NumMethods.secant(func, a, b, eps);
            case "simple_iteration" -> {
                if (x0 == null) x0 = (a + b) / 2.0;
                result = NumMethods.simpleIteration(func, a, b, x0, eps);
            }
            default -> { return Response.status(Response.Status.BAD_REQUEST).entity(CalculationResponse.error("Неизвестный метод")).build(); }
        }

        return buildResponse(result);
    }

    @GET
    @Path("/functions")
    public Response getAvailableFunctions() {
        return Response.ok(new FunctionsListResponse()).build();
    }

    @GET
    @Path("/methods")
    public Response getAvailableMethods() {
        return Response.ok(new MethodsListResponse()).build();
    }

    private Response buildResponse(CalculationResponse resp) {
        if (resp.isSuccess()) {
            return Response.ok(resp).build();
        }
        return Response.status(Response.Status.BAD_REQUEST).entity(resp).build();
    }

    public static CalculationResponse success(ResultData data) {
        CalculationResponse resp = success(data);
        return resp;
    }
}