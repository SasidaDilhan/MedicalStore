package com.medicalstore.controller;

import com.medicalstore.model.Medicine;
import com.medicalstore.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/search-medicine")
public class SearchMedicineServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String productFilePath = getServletContext().getRealPath("/WEB-INF/data/products.txt");
        ProductService productService = new ProductService(productFilePath);

        String id = request.getParameter("id");

        if (id != null && !id.trim().isEmpty()) {
            Medicine medicine = productService.getMedicineById(id);

            if (medicine != null) {
                request.setAttribute("medicine", medicine);
            } else {
                request.setAttribute("error", "Medicine not found.");
            }
        }

        request.getRequestDispatcher("/search-medicine.jsp").forward(request, response);
    }
}