package com.marsexplorer.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class XmlStylesheetFilter extends OncePerRequestFilter {

    private static final String XSL_INSTRUCTION =
            "<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/mars-explorer.xsl\"?>\n";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        ContentCachingResponseWrapper wrappedResponse =
                new ContentCachingResponseWrapper(response);

        try {
            filterChain.doFilter(request, wrappedResponse);

            String contentType = wrappedResponse.getContentType();

            if (contentType != null &&
                    (contentType.contains("application/xml")
                            || contentType.contains("text/xml"))) {

                byte[] originalBody = wrappedResponse.getContentAsByteArray();
                byte[] instruction = XSL_INSTRUCTION.getBytes(StandardCharsets.UTF_8);

                wrappedResponse.resetBuffer();

                wrappedResponse.getOutputStream().write(instruction);
                wrappedResponse.getOutputStream().write(originalBody);

                wrappedResponse.setContentLength(
                        instruction.length + originalBody.length
                );
            }
        } finally {
            wrappedResponse.copyBodyToResponse();
        }
    }
}