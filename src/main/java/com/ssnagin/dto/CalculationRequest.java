package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalculationRequest {

    @JsonProperty
    private String type; // eq или sys
    
    @JsonProperty("function")
    private String function; // "g1", "g2", "g3" или "sys13"

    @JsonProperty("method")
    private String method;   // "bisection", "secant", "simple_iteration", "newton"

    @JsonProperty("intervalA")
    private Double intervalA;

    @JsonProperty("intervalB")
    private Double intervalB;

    @JsonProperty("x0")
    private Double x0;

    @JsonProperty("y0")
    private Double y0; // для систем

    @JsonProperty("epsilon")
    private Double epsilon;
}
