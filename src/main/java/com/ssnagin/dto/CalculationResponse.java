package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
public class CalculationResponse {

    @JsonProperty("success")
    private boolean success;

    @JsonProperty("data")
    private ResultData data;

    @JsonProperty("error")
    private String error;

    @JsonProperty("iterations")
    private List<IterationStep> iterations; // для отладки/отчета

    public CalculationResponse() {}

    public static CalculationResponse success(ResultData data, List<IterationStep> steps) {
        CalculationResponse resp = new CalculationResponse();
        resp.success = true;
        resp.data = data;
        resp.iterations = steps;
        return resp;
    }

    public static CalculationResponse error(String message) {
        CalculationResponse resp = new CalculationResponse();
        resp.success = false;
        resp.error = message;
        return resp;
    }
}