package com.smartcampus.mapper;

import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.MediaType;

import java.util.HashMap;
import java.util.Map;

@Provider
public class GlobalExceptionMapper
        implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(
            Throwable ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put(
                "error",
                "Internal server error");

        return Response
                .status(500)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}