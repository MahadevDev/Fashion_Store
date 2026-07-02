package com.fashion_store.controller;

import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/google-callback")
public class GoogleCallbackServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String code = request.getParameter("code");

        if (code == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        HttpSession session = request.getSession();

        User user = new User();

        user.setUserId(1);
        user.setName("Rahul Sharma");
        user.setEmail("rahul@gmail.com");
        user.setRole("USER");
        user.setActive(true);

        session.setAttribute("user", user);

        response.sendRedirect(request.getContextPath() + "/home");
    }
}