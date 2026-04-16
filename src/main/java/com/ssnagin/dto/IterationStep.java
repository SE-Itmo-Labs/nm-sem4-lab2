package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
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
}