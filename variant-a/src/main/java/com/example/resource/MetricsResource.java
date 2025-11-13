package com.example.resource;

import io.micrometer.prometheus.PrometheusMeterRegistry;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/metrics")
public class MetricsResource {
    
    private final PrometheusMeterRegistry registry;
    
    @Inject
    public MetricsResource(PrometheusMeterRegistry registry) {
        this.registry = registry;
        System.out.println("✅ MetricsResource instantiated with registry: " + registry);
    }
    
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response getMetrics() {
        String metrics = registry.scrape();
        System.out.println("📊 Metrics endpoint called, returning " + metrics.length() + " bytes");
        return Response.ok(metrics).build();
    }
}
