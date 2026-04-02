package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class FunctionsListResponse {

    @JsonProperty("functions")
    private List<FunctionInfo> functions;

    public FunctionsListResponse() {
        this.functions = List.of(
                new FunctionInfo("g1", "f(x) = x³ + 4.81x² - 17.37x + 5.38", "Вариант 13",
                        new double[]{-7.291, 0.345, 2.136}),
                new FunctionInfo("g2", "f(x) = e^x + 4x² - 22.8x", "Доп. функция 1",
                        new double[]{2.146}),
                new FunctionInfo("g3", "f(x) = sin(x²) + 0.3x", "Доп. функция 2",
                        new double[]{1.234}),
                new FunctionInfo("sys13", "{ sin(y+2x)=2; y+cos(x-1)=0.7 }", "Система варианта 13",
                        null)
        );
    }

    public List<FunctionInfo> getFunctions() { return functions; }
    public void setFunctions(List<FunctionInfo> functions) { this.functions = functions; }

    public static class FunctionInfo {
        @JsonProperty("id")
        private String id;
        @JsonProperty("name")
        private String name;
        @JsonProperty("description")
        private String description;
        @JsonProperty("knownRoots")
        private double[] knownRoots;

        public FunctionInfo(String id, String name, String description, double[] knownRoots) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.knownRoots = knownRoots;
        }

        // Getters
        public String getId() { return id; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public double[] getKnownRoots() { return knownRoots; }
    }
}