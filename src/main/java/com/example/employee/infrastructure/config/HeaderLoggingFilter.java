package com.example.employee.infrastructure.config;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.Logger;

import java.io.IOException;

/**
 * Filtro para registrar los headers de las peticiones en los logs.
 */
@Provider
public class HeaderLoggingFilter implements ContainerRequestFilter {

    private static final Logger LOG = Logger.getLogger(HeaderLoggingFilter.class);

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        LOG.info("Petición recibida: " + requestContext.getMethod() + " " + requestContext.getUriInfo().getPath());
        requestContext.getHeaders().forEach((key, value) -> {
            LOG.debug("Header: " + key + " = " + value);
        });
    }
}
