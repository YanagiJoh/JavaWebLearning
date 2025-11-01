package com.javaweb.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/servlet1")
public class Servlet1 extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("servlet1 実行された");
        System.out.println("servlet1 got money：" + req.getParameterValues("money"));
        //resp.sendRedirect("servlet2");
        //resp.sendRedirect("a.html");
        //resp.sendRedirect("WEB-INF/b.html");
        resp.sendRedirect("https://www.google.co.jp/");

    }
}
