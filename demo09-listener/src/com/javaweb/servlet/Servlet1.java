package com.javaweb.servlet;

import com.javaweb.listener.MyActivationListener;
import com.javaweb.listener.SessionBindingListener;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/servlet1")
public class Servlet1 extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        ServletContext application = this.getServletContext();
        application.setAttribute("keya", "valuea");

        HttpSession session = req.getSession();

        SessionBindingListener sb1 = new SessionBindingListener();
        session.setAttribute("sb1", sb1);
        session.removeAttribute("sb1");

        MyActivationListener myActivationListener = new MyActivationListener();
        session.setAttribute("lis", myActivationListener);

        session.invalidate();

    }
}
