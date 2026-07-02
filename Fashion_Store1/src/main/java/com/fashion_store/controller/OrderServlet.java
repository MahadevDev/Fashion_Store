package com.fashion_store.controller;

import com.fashion_store.dao.OrderDAO;
import com.fashion_store.dao.OrderItemDAO;
import com.fashion_store.dao.impl.OrderDAOImpl;
import com.fashion_store.dao.impl.OrderItemDAOImpl;
import com.fashion_store.model.Order;
import com.fashion_store.model.OrderItem;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAOImpl();
    private OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        List<Order> orders =
                orderDAO.getOrdersByUserId(user.getUserId());

        Map<Integer, List<OrderItem>> orderItemsMap =
                new HashMap<>();

        for (Order order : orders) {
            orderItemsMap.put(
                    order.getOrderId(),
                    orderItemDAO.getItemsByOrderId(order.getOrderId())
            );
        }

        request.setAttribute("orders", orders);
        request.setAttribute("orderItemsMap", orderItemsMap);

        request.getRequestDispatcher("/WEB-INF/views/orders.jsp")
                .forward(request, response);
    }
}