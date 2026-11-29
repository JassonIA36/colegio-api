package com.example.jasson;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.Map;

@Provider
public class ErrorMapper implements ExceptionMapper<WebApplicationException> {

    @Override
    public Response toResponse(WebApplicationException e) {
        Response original = e.getResponse();

        if (original.hasEntity()) {
            return original;
        }

        return Response.status(original.getStatus())
                .type(MediaType.APPLICATION_JSON)
                .entity(Map.of("mensaje", e.getMessage()))
                .build();
    }
}