package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class FunctionsListResponse {

    @JsonProperty("functions")
    private List<FunctionInfo> functions;

    public FunctionsListResponse() {

        this.functions = List.of(
                new FunctionInfo("g1", "f(x) = 0.4x⁴ - (x - 0.1)² + 0.2", "Основная функция",
                        new double[]{-1.62101, -0.3542, 0.60281, 1.3724}),
                new FunctionInfo("g2", "f(x) = e^x + 4x² - 22.8x", "Доп. функция 1",
                        new double[]{0.3574, 2.15329}),
                new FunctionInfo("g3", "f(x) = sin(x²) + 0.3x", "Доп. функция 2",
                        new double[]{-2.89368, -2.68715, -1.6227, -0.30041, 0, 1.93977, 2.34575,3.29214,3.32597}),
                new FunctionInfo("sys13", "{ sin(y+2x)=2; y+cos(x-1)=0.7 }", "Система уравнений",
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