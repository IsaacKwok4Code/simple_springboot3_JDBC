package com.yin4learn.myfirstsp4app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

@Configuration
public class RequestLoggingFilterConfig {

    @Bean
    public CommonsRequestLoggingFilter requestLoggingFilter() {
        RequestLoggingFilter filter = new RequestLoggingFilter();
        filter.setIncludeClientInfo(true); // Include client IP address and session ID
        filter.setIncludeQueryString(true); // Include query string parameters
        filter.setIncludePayload(true); // Include request payload (body)
        filter.setMaxPayloadLength(1000); // Set max payload length to avoid excessively long logs
        filter.setIncludeHeaders(false); // Exclude request headers by default
        filter.setBeforeMessagePrefix("BEFORE REQUEST : "); // Prefix for logs before request processing
        filter.setAfterMessageSuffix("AFTER REQUEST : "); // Suffix for logs after request processing
        return filter;
    }
}
