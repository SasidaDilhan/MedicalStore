package com.medicalstore.controller;

import com.medicalstore.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/delete-medicine")
public class DeleteMedicineServlet extends HttpServlet {

    private ProductService getProductService(HttpServletRequest request) {
        String productFilePath = request.getServletContext().getRealPath("/WEB-INF/data/products.txt");
        return new ProductService(productFilePath);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        if (id != null && !id.trim().isEmpty()) {
            getProductService(request).deleteMedicine(id);
        }
        request.setAttribute("message", "Medicine added successfully!");
        response.sendRedirect("medicines");
    }
}