package com.invex.adapter.in.logging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;

@Component
@Slf4j
public class RequestHeaderLoggingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void doFilter(javax.servlet.ServletRequest servletRequest,
                         javax.servlet.ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;

        Enumeration<String> headerNames = request.getHeaderNames();
        if (headerNames != null) {
            StringBuilder headersLog = new StringBuilder("=== Incoming Request Headers ===\n");
            Collections.list(headerNames)
                    .forEach(headerName ->
                            headersLog.append(headerName)
                                    .append(": ")
                                    .append(request.getHeader(headerName))
                                    .append("\n")
                    );
            headersLog.append("=== End of Headers ===");

            log.info(headersLog.toString());
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public void destroy() {
    }
}