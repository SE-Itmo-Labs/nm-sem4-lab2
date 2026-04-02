package com.ssnagin;

import com.ssnagin.resources.CalculationResource;
import com.fasterxml.jackson.jaxrs.json.JacksonJsonProvider;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/api")
public class RootApplication extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();

        // Ресурсы
        resources.add(CalculationResource.class);

        // JSON провайдер
        resources.add(JacksonJsonProvider.class);

        return resources;
    }
}