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

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String search = request.getParameter("search");
        String categoryParam = request.getParameter("category");
        String minParam = request.getParameter("minPrice");
        String maxParam = request.getParameter("maxPrice");
        String sort = request.getParameter("sort");

        int categoryId = 0;
        double minPrice = 0;
        double maxPrice = 9999999;

        try {
            if (categoryParam != null && !categoryParam.isEmpty()) {
                categoryId = Integer.parseInt(categoryParam);
            }

            if (minParam != null && !minParam.isEmpty()) {
                minPrice = Double.parseDouble(minParam);
            }

            if (maxParam != null && !maxParam.isEmpty()) {
                maxPrice = Double.parseDouble(maxParam);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (sort == null || sort.isEmpty()) {
            sort = "latest";
        }

        List<Product> products = productDAO.filterProducts(
                search,
                categoryId,
                minPrice,
                maxPrice,
                sort
        );

        request.setAttribute("products", products);
        request.setAttribute("search", search);
        request.setAttribute("category", categoryId);
        request.setAttribute("minPrice", minParam);
        request.setAttribute("maxPrice", maxParam);
        request.setAttribute("sort", sort);

        request.getRequestDispatcher("/WEB-INF/views/products.jsp")
                .forward(request, response);
    }
}