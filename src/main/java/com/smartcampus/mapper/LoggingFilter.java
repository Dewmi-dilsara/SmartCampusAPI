package com.smartcampus.mapper;

import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;

import javax.ws.rs.ext.Provider;

import java.io.IOException;
import java.util.logging.Logger;

@Provider
public class LoggingFilter
        implements ContainerRequestFilter,
                   ContainerResponseFilter {

    private static final Logger logger =
            Logger.getLogger(
                    LoggingFilter.class.getName());

    // ==============================
    // REQUEST LOGGING
    // ==============================

    @Override
    public void filter(
            ContainerRequestContext requestContext)
            throws IOException {

        logger.info(
                "Request: "
                        + requestContext.getMethod()
                        + " "
                        + requestContext.getUriInfo()
                                .getRequestUri());
    }

    // ==============================
    // RESPONSE LOGGING
    // ==============================

    @Override
    public void filter(
            ContainerRequestContext requestContext,
            ContainerResponseContext responseContext)
            throws IOException {

        logger.info(
                "Response Status: "
                        + responseContext.getStatus());
    }
}