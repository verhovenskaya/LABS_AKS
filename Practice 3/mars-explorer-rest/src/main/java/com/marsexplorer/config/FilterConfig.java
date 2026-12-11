package com.marsexplorer.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<XmlStylesheetFilter> xmlStylesheetFilter() {
        FilterRegistrationBean<XmlStylesheetFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new XmlStylesheetFilter());
        registration.addUrlPatterns("/api/*");
        registration.setOrder(1);

        return registration;
    }
}