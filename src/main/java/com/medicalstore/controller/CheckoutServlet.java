package com.medicalstore.controller;

import com.medicalstore.model.CartItem;
import com.medicalstore.model.Order;
import com.medicalstore.service.CartService;
import com.medicalstore.service.OrderService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private CartService getCartService(HttpServletRequest request) {
        String cartFilePath = request.getServletContext().getRealPath("/WEB-INF/data/cart.txt");
        return new CartService(cartFilePath);
    }

    private OrderService getOrderService(HttpServletRequest request) {
        String orderFilePath = request.getServletContext().getRealPath("/WEB-INF/data/orders.txt");
        return new OrderService(orderFilePath);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        CartService cartService = getCartService(request);
        OrderService orderService = getOrderService(request);

        List<CartItem> cartItems = cartService.getAllCartItems();

        if (cartItems == null || cartItems.isEmpty()) {
            request.setAttribute("message", "Cart is empty. Please add medicines first.");
            request.getRequestDispatcher("/checkout-success.jsp").forward(request, response);
            return;
        }

        String userId = "U001"; // temporary until login is completed

        for (CartItem item : cartItems) {
            String orderId = orderService.generateOrderId();
            double totalPrice = item.getTotal();

            Order order = new Order(
                    orderId,
                    userId,
                    item.getMedicineId(),
                    item.getQuantity(),
                    totalPrice,
                    "PENDING"
            );

            orderService.placeOrder(order);
        }

        cartService.clearCart();

        request.setAttribute("message", "Order placed successfully!");
        request.getRequestDispatcher("/checkout-success.jsp").forward(request, response);
    }
}