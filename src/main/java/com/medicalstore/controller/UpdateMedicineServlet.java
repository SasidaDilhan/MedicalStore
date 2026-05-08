package com.medicalstore.controller;

import com.medicalstore.model.Medicine;
import com.medicalstore.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/edit-medicine")
public class UpdateMedicineServlet extends HttpServlet {

    private ProductService getProductService(HttpServletRequest request) {
        String productFilePath = request.getServletContext().getRealPath("/WEB-INF/data/products.txt");
        return new ProductService(productFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        if (id != null && !id.trim().isEmpty()) {
            Medicine medicine = getProductService(request).getMedicineById(id);

            if (medicine != null) {
                request.setAttribute("medicine", medicine);
            } else {
                request.setAttribute("error", "Medicine not found.");
            }
        }

        request.getRequestDispatcher("/edit-medicine.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));
        String expiryDate = request.getParameter("expiryDate");

        boolean updated = getProductService(request).updateMedicine(id, name, price, stock, expiryDate);

        if (updated) {
            request.setAttribute("message", "Medicine updated successfully!");
            request.setAttribute("medicine", getProductService(request).getMedicineById(id));
        } else {
            request.setAttribute("error", "Medicine update failed.");
        }

        request.getRequestDispatcher("/edit-medicine.jsp").forward(request, response);
    }
}