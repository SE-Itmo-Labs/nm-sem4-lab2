package com.ssnagin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class MethodsListResponse {

    @JsonProperty("equationMethods")
    private List<MethodInfo> equationMethods;

    @JsonProperty("systemMethods")
    private List<MethodInfo> systemMethods;

    public MethodsListResponse() {
        this.equationMethods = List.of(
                new MethodInfo("bisection", "Метод половинного деления", "Требуется интервал [a,b] с f(a)*f(b)<0"),
                new MethodInfo("secant", "Метод секущих", "Требуется начальное приближение или интервал"),
                new MethodInfo("simple_iteration", "Метод простой итерации", "Требуется преобразование к x=φ(x)"),
                new MethodInfo("newton", "Метод Ньютона", "Требуется f(x) и f'(x), начальное приближение")
        );
        this.systemMethods = List.of(
                new MethodInfo("newton", "Метод Ньютона для систем", "Требуется Якобиан системы"),
                new MethodInfo("simple_iteration", "Метод простой итерации для систем", "Требуется проверка сходимости")
        );
    }

    public static class MethodInfo {
        @JsonProperty("id")
        private String id;
        @JsonProperty("name")
        private String name;
        @JsonProperty("requirements")
        private String requirements;

        public MethodInfo(String id, String name, String requirements) {
            this.id = id;
            this.name = name;
            this.requirements = requirements;
        }

        // Getters
        public String getId() { return id; }
        public String getName() { return name; }
        public String getRequirements() { return requirements; }
    }

    // Getters
    public List<MethodInfo> getEquationMethods() { return equationMethods; }
    public List<MethodInfo> getSystemMethods() { return systemMethods; }
}