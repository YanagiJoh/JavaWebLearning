package com.javaweb.filters;

import jakarta.servlet.*;

import java.io.IOException;

public class LifeCycleFilter implements Filter {

    public LifeCycleFilter() {
        System.out.println("コンストラクタ");
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("初期化");
        System.out.println(filterConfig.getInitParameter("datetimePattern"));
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("フィルターメソッド");
        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public void destroy() {
        System.out.println("メソッドが消滅");
    }
}
