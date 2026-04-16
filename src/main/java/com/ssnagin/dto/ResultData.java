package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultData {

    @JsonProperty("root")
    private Double root; // для уравнений

    @JsonProperty("roots")
    private Double[] roots; // массив корней, если их несколько

    @JsonProperty("solution")
    private SystemSolution solution; // для систем {x, y}

    @JsonProperty("fValue")
    private Double fValue; // f(root)

    @JsonProperty("iterations")
    private Integer iterationsCount;

    @JsonProperty("error")
    private Double finalError;

    @JsonProperty("method")
    private String method;

    @JsonProperty("function")
    private String function;
}