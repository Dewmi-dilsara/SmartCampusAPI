package com.smartcampus.resource;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import java.util.HashMap;
import java.util.Map;

@Path("/")
public class DiscoveryResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, Object> getDiscovery() {

        // Main response object
        Map<String, Object> response =
                new HashMap<>();

        // ==============================
        // API NAME (IMPORTANT)
        // ==============================

        response.put(
                "api",
                "Smart Campus API"
        );

        // ==============================
        // VERSION
        // ==============================

        response.put(
                "version",
                "v1"
        );

        // ==============================
        // CONTACT (FIXED from "admin")
        // ==============================

        response.put(
                "contact",
                "admin@smartcampus.com"
        );

        // ==============================
        // RESOURCE LINKS
        // ==============================

        Map<String, String> resources =
                new HashMap<>();

        resources.put(
                "rooms",
                "/api/v1/rooms"
        );

        resources.put(
                "sensors",
                "/api/v1/sensors"
        );

        // ⭐ IMPORTANT — ADD READINGS
        resources.put(
                "readings",
                "/api/v1/readings"
        );

        response.put(
                "resources",
                resources
        );

        return response;
    }
}