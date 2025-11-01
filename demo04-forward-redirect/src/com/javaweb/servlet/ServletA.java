package com.javaweb.servlet;

import jakarta.servlet.RequestDispatcher;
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

        System.out.println("ServletAが実行された");

        String money = req.getParameter("money");
        System.out.println("ServletA获得参数:money = " + money);

        //RequestDispatcher requestDispatcher = req.getRequestDispatcher("servletB");
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("WEB-INF/b.html");
        requestDispatcher.forward(req,resp);

    }
}
