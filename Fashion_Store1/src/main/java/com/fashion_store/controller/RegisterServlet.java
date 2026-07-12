package com.fashion_store.controller;

import com.fashion_store.dao.UserDAO;
import com.fashion_store.dao.impl.UserDAOImpl;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/register.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");

        // Check email already exists
        if (userDAO.isEmailExists(email)) {

            request.setAttribute(
                    "error",
                    "Email already exists"
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp"
            ).forward(request, response);

            return;
        }

        // Create user
        User user = new User(
                name,
                email,
                password,
                phone
        );

        boolean status = userDAO.insertUser(user);

        if (status) {

            HttpSession session = request.getSession();

            // Success popup after register
            session.setAttribute(
                    "successMessage",
                    "Registration Successful!"
            );

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

        } else {

            request.setAttribute(
                    "error",
                    "Registration Failed"
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp"
            ).forward(request, response);
        }
    }
}