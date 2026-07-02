package com.fashion_store.controller;

import com.fashion_store.dao.ProductDAO;
import com.fashion_store.dao.impl.ProductDAOImpl;
import com.fashion_store.model.Product;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/edit-product")
public class EditProductServlet extends HttpServlet {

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

        int id = Integer.parseInt(request.getParameter("id"));

        Product product = productDAO.getProductById(id);

        request.setAttribute("product", product);

        request.getRequestDispatcher("/WEB-INF/views/edit-product.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String name = request.getParameter("name");
        String brand = request.getParameter("brand");
        String description = request.getParameter("description");
        String imageUrl = request.getParameter("imageUrl");

        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        double price = Double.parseDouble(request.getParameter("price"));

        Product product = new Product();

        product.setId(id);
        product.setName(name);
        product.setBrand(brand);
        product.setDescription(description);
        product.setCategoryId(categoryId);
        product.setImageUrl(imageUrl);
        product.setPrice(price);

        productDAO.updateProduct(product);

        response.sendRedirect(request.getContextPath() + "/admin/products");
    }
}