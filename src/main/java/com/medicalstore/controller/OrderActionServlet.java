package com.medicalstore.controller;

import com.medicalstore.service.OrderService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/order-action")
public class OrderActionServlet extends HttpServlet {

    private OrderService getOrderService(HttpServletRequest request) {
        String orderFilePath = request.getServletContext().getRealPath("/WEB-INF/data/orders.txt");
        return new OrderService(orderFilePath);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String orderId = request.getParameter("orderId");

        OrderService orderService = getOrderService(request);

        if ("update".equals(action)) {
            String status = request.getParameter("status");
            orderService.updateOrderStatus(orderId, status);
        }

        if ("delete".equals(action)) {
            orderService.deleteOrder(orderId);
        }

        response.sendRedirect("orders");
    }
}