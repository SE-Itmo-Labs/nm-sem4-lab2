package com.ssnagin.resources;


import com.ssnagin.dto.*;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/calculate")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CalculationResource {

    @POST
    public Response calculate(CalculationRequest request) {
        // Валидация базовых параметров
        if (request.getFunction() == null || request.getFunction().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(CalculationResponse.error("Function not specified"))
                    .build();
        }

        if (request.getMethod() == null || request.getMethod().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(CalculationResponse.error("Method not specified"))
                    .build();
        }

        // Для уравнений проверяем интервал
        if (!"sys13".equals(request.getFunction())) {
            if (request.getIntervalA() == null || request.getIntervalB() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(CalculationResponse.error("Interval [a, b] required for equation solving"))
                        .build();
            }
            if (request.getIntervalA() >= request.getIntervalB()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(CalculationResponse.error("Invalid interval: a must be < b"))
                        .build();
            }
        }

        // MOCK-ответы для варианта 13
        CalculationResponse response = generateMockResponse(request);

        return Response.ok(response).build();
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

    /**
     * Генерация мок-ответов для варианта 13
     */
    private CalculationResponse generateMockResponse(CalculationRequest req) {
        ResultData data = new ResultData();
        data.setMethod(req.getMethod());
        data.setFunction(req.getFunction());
        data.setFinalError(req.getEpsilon() != null ? req.getEpsilon() : 0.0001);
        data.setIterationsCount((int) (Math.random() * 10) + 3); // 3-12 итераций

        // Мок-значения корней для функции варианта 13:
        // f(x) = x³ + 4.81x² - 17.37x + 5.38
        // Корни примерно: x₁ ≈ -7.291, x₂ ≈ 0.345, x₃ ≈ 2.136

        if ("sys13".equals(req.getFunction())) {
            // Система: { sin(y+2x)=2; y+cos(x-1)=0.7 }
            // Решение: x ≈ 1.146, y ≈ -0.289
            data.setSolution(new SystemSolution(1.146, -0.289));
            data.setfValue(null);
        } else {
            // Определяем, какой корень ищем по интервалу
            Double a = req.getIntervalA();
            Double b = req.getIntervalB();
            Double mockRoot, mockFValue;

            if (a < -4 && b > -4) {
                // Интервал для первого корня [-9, -4]
                mockRoot = -7.291;
                mockFValue = 0.0001;
            } else if (a < 1.5 && b > -4) {
                // Интервал для второго корня [-4, 1.5]
                mockRoot = 0.345;
                mockFValue = -0.0002;
            } else if (a >= 1.5) {
                // Интервал для третьего корня [1.5, 5]
                mockRoot = 2.136;
                mockFValue = 0.00005;
            } else {
                // Дефолтное значение
                mockRoot = 1.2345;
                mockFValue = 0.0001;
            }

            data.setRoot(mockRoot);
            data.setfValue(mockFValue);
        }

        return CalculationResponse.success(data);
    }
}
