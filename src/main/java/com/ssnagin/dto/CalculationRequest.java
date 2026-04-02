package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CalculationRequest {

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

    // Getters and Setters
    public String getFunction() { return function; }
    public void setFunction(String function) { this.function = function; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public Double getIntervalA() { return intervalA; }
    public void setIntervalA(Double intervalA) { this.intervalA = intervalA; }

    public Double getIntervalB() { return intervalB; }
    public void setIntervalB(Double intervalB) { this.intervalB = intervalB; }

    public Double getX0() { return x0; }
    public void setX0(Double x0) { this.x0 = x0; }

    public Double getY0() { return y0; }
    public void setY0(Double y0) { this.y0 = y0; }

    public Double getEpsilon() { return epsilon; }
    public void setEpsilon(Double epsilon) { this.epsilon = epsilon; }
}
