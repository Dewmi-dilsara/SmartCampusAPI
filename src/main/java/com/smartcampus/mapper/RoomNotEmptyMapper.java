package com.smartcampus.mapper;

import com.smartcampus.exception.RoomNotEmptyException;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;

@Provider
public class RoomNotEmptyMapper
        implements ExceptionMapper<RoomNotEmptyException> {

    @Override
    public Response toResponse(
            RoomNotEmptyException ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put(
                "error",
                ex.getMessage()
        );

        return Response
                .status(Response.Status.CONFLICT)
                .entity(error)

                // ⭐ THIS LINE FIXES YOUR ERROR
                .type(MediaType.APPLICATION_JSON)

                .build();
    }
}