package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SystemSolution {

    @JsonProperty("x")
    private Double x;

    @JsonProperty("y")
    private Double y;

    public SystemSolution() {}

    public SystemSolution(Double x, Double y) {
        this.x = x;
        this.y = y;
    }

    // Getters and Setters
    public Double getX() { return x; }
    public void setX(Double x) { this.x = x; }

    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }
}
