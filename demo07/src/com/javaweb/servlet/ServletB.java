package com.javaweb.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/servletB")
public class ServletB extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String reqMsg = (String) req.getAttribute("request");
        System.out.println("请求域:" + reqMsg);

        HttpSession session = req.getSession();
        String sessMsg = (String) session.getAttribute("session");
        System.out.println("会话域:" + sessMsg);

        ServletContext application = getServletContext();
        String appMsg = (String) application.getAttribute("application");
        System.out.println("应用域:" + appMsg);

    }
}
