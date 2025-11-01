package com.javaweb.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggingFilter implements Filter {

    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String requestURI = request.getRequestURI();
        String datetime = dateFormat.format(new Date());
        String beforeLogging = requestURI + "は" + datetime + "にアクセスされた";
        System.out.println(beforeLogging);

        long t1 = System.currentTimeMillis();

        filterChain.doFilter(servletRequest, servletResponse);

        long t2 = System.currentTimeMillis();

        String afeterLogging = requestURI + "资源在" + datetime + "的请求耗时：" + (t2 - t1) + "毫秒";
        System.out.println(afeterLogging);

    }
}
