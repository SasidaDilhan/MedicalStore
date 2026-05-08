package com.medicalstore.controller;

import com.medicalstore.model.CartItem;
import com.medicalstore.model.Medicine;
import com.medicalstore.service.CartService;
import com.medicalstore.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private CartService getCartService(HttpServletRequest request) {
        String cartFilePath = request.getServletContext().getRealPath("/WEB-INF/data/cart.txt");
        return new CartService(cartFilePath);
    }

    private ProductService getProductService(HttpServletRequest request) {
        String productFilePath = request.getServletContext().getRealPath("/WEB-INF/data/products.txt");
        return new ProductService(productFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<CartItem> cartItems = getCartService(request).getAllCartItems();
        request.setAttribute("cartItems", cartItems);
        request.getRequestDispatcher("/cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        CartService cartService = getCartService(request);

        if ("add".equals(action)) {
            String medicineId = request.getParameter("medicineId");
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            Medicine medicine = getProductService(request).getMedicineById(medicineId);

            if (medicine != null) {
                String userId = "U001";
                cartService.addToCart(userId, medicine.getId(), medicine.getName(), quantity, medicine.getPrice());
            }
        }

        if ("update".equals(action)) {
            String cartId = request.getParameter("cartId");
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            if (quantity > 0) {
                cartService.updateQuantity(cartId, quantity);
            }
        }

        if ("remove".equals(action)) {
            String cartId = request.getParameter("cartId");
            cartService.removeCartItem(cartId);
        }

        response.sendRedirect("cart");
    }
}