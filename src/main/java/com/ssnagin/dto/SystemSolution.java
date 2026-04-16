package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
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
}
