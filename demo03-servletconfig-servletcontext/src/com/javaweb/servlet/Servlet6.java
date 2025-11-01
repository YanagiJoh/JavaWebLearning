package com.javaweb.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/servlet6")
public class Servlet6 extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setStatus(200);
        //resp.setHeader("aaa","valuea");
        //resp.setHeader("Content-Type","text/html");
        //resp.setHeader("Content-Length","1234");
        String info = "<h1>hello</h1>";
        resp.setContentType("text/html");
        resp.setContentLength(info.getBytes().length);

        PrintWriter writer = resp.getWriter();
        writer.write(info);

    }
}
