package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public class CalculationResponse {

    @JsonProperty("success")
    private boolean success;

    @JsonProperty("data")
    private ResultData data;

    @JsonProperty("error")
    private String error;

    @JsonProperty("iterations")
    private List<IterationStep> iterations; // для отладки/отчета

    // Constructors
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

    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public ResultData getData() { return data; }
    public void setData(ResultData data) { this.data = data; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public List<IterationStep> getIterations() { return iterations; }
    public void setIterations(List<IterationStep> iterations) { this.iterations = iterations; }
}