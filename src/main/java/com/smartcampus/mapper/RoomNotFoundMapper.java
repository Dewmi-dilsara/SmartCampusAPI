package com.smartcampus.mapper;

import com.smartcampus.exception.RoomNotFoundException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;

@Provider
public class RoomNotFoundMapper
        implements ExceptionMapper<RoomNotFoundException> {

    @Override
    public Response toResponse(
            RoomNotFoundException ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put(
                "error",
                ex.getMessage()
        );

        return Response
                .status(Response.Status.NOT_FOUND)
                .entity(error)
                .type("application/json")
                .build();
    }
}