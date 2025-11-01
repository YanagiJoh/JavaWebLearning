package com.javaweb.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/servletA")
public class ServletA extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("servletA");
//        ServletContext servletContext = req.getServletContext();
//        String contextPath = servletContext.getContextPath();
//        resp.sendRedirect(contextPath + "/servletB");
        resp.sendRedirect("/servletB");
        //resp.sendRedirect("/demo5_path_war_exploded/servletB");

//        req.getRequestDispatcher("servletB").forward(req,resp);

    }
}
