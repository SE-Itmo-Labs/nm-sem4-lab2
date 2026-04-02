package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IterationStep {

    @JsonProperty("step")
    private Integer step;

    @JsonProperty("values")
    private Object values; // Map или конкретный объект в зависимости от метода

    @JsonProperty("error")
    private Double error;

    public IterationStep() {}

    public IterationStep(Integer step, Object values, Double error) {
        this.step = step;
        this.values = values;
        this.error = error;
    }

    // Getters and Setters
    public Integer getStep() { return step; }
    public void setStep(Integer step) { this.step = step; }

    public Object getValues() { return values; }
    public void setValues(Object values) { this.values = values; }

    public Double getError() { return error; }
    public void setError(Double error) { this.error = error; }
}