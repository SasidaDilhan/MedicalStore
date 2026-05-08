package com.medicalstore.controller;

import com.medicalstore.model.Order;
import com.medicalstore.service.OrderService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/orders")
public class OrdersServlet extends HttpServlet {

    private OrderService getOrderService(HttpServletRequest request) {
        String orderFilePath = request.getServletContext().getRealPath("/WEB-INF/data/orders.txt");
        return new OrderService(orderFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Order> orders = getOrderService(request).getAllOrders();
        request.setAttribute("orders", orders);

        request.getRequestDispatcher("/orders.jsp").forward(request, response);
    }
}