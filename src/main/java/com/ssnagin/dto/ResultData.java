package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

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

    // Getters and Setters
    public Double getRoot() { return root; }
    public void setRoot(Double root) { this.root = root; }

    public Double[] getRoots() { return roots; }
    public void setRoots(Double[] roots) { this.roots = roots; }

    public SystemSolution getSolution() { return solution; }
    public void setSolution(SystemSolution solution) { this.solution = solution; }

    public Double getfValue() { return fValue; }
    public void setfValue(Double fValue) { this.fValue = fValue; }

    public Integer getIterationsCount() { return iterationsCount; }
    public void setIterationsCount(Integer iterationsCount) { this.iterationsCount = iterationsCount; }

    public Double getFinalError() { return finalError; }
    public void setFinalError(Double finalError) { this.finalError = finalError; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getFunction() { return function; }
    public void setFunction(String function) { this.function = function; }
}