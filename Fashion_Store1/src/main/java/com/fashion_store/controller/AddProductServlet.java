package com.fashion_store.controller;

import com.fashion_store.dao.ProductDAO;
import com.fashion_store.dao.impl.ProductDAOImpl;
import com.fashion_store.model.Product;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/add-product")
public class AddProductServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/add-product.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String brand = request.getParameter("brand");
        String description = request.getParameter("description");
        String imageUrl = request.getParameter("imageUrl");

        int categoryId = Integer.parseInt(request.getParameter("categoryId"));

        Product product = new Product();

        product.setName(name);
        product.setBrand(brand);
        product.setDescription(description);
        product.setCategoryId(categoryId);
        product.setImageUrl(imageUrl);

        boolean status = productDAO.insertProduct(product);

        if (status) {
            response.sendRedirect(request.getContextPath() + "/admin/products");
        } else {
            request.setAttribute("error", "Product not added. Please try again.");
            request.getRequestDispatcher("/WEB-INF/views/add-product.jsp")
                    .forward(request, response);
        }
    }
}