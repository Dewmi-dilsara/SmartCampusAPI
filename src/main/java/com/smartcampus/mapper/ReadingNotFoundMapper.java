package com.smartcampus.mapper;

import com.smartcampus.exception.ReadingNotFoundException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;

@Provider
public class ReadingNotFoundMapper
        implements ExceptionMapper<ReadingNotFoundException> {

    @Override
    public Response toResponse(
            ReadingNotFoundException ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put("error", ex.getMessage());

        return Response.status(
                Response.Status.NOT_FOUND)
                .entity(error)
                .build();
    }
}