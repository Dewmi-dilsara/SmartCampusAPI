package com.smartcampus.mapper;

import com.smartcampus.exception.SensorUnavailableException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import javax.ws.rs.core.MediaType;

import java.util.HashMap;
import java.util.Map;

@Provider
public class SensorUnavailableMapper
        implements ExceptionMapper<SensorUnavailableException> {

    @Override
    public Response toResponse(
            SensorUnavailableException ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put(
                "error",
                ex.getMessage());

        return Response
                .status(403)   // ⭐ REQUIRED
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}