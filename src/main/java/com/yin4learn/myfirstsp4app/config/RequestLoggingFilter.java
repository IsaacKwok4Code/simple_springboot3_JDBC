package com.yin4learn.myfirstsp4app.config;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

public class RequestLoggingFilter extends CommonsRequestLoggingFilter {
    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected boolean shouldLog(HttpServletRequest request) {
        return true;
    }

    @Override
    protected void beforeRequest(HttpServletRequest request, String message) {
        log.info("Incoming request: {}", request.toString());
        log.info("Incoming message: {}", message);
    }

    @Override
    protected void afterRequest(HttpServletRequest request, String message) {
        log.info("Incoming request: {}", request.toString());
        log.info("Incoming message: {}", message);
    }

}
