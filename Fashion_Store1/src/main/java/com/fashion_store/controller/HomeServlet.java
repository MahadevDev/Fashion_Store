package com.fashion_store.controller;

import com.fashion_store.dao.ProductDAO;
import com.fashion_store.dao.impl.ProductDAOImpl;
import com.fashion_store.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        String category = req.getParameter("category");

        List<Product> products;

        if (category != null && !category.isEmpty()) {

            int categoryId = Integer.parseInt(category);

            products = productDAO.getProductsByCategory(categoryId);

        } else {

            products = productDAO.getAllProducts();
        }

        req.setAttribute("products", products);

        req.getRequestDispatcher("/WEB-INF/views/home.jsp")
                .forward(req, resp);
    }
}