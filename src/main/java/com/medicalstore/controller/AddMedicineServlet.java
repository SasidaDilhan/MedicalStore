package com.medicalstore.controller;

import com.medicalstore.model.Medicine;
import com.medicalstore.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/add-medicine")
public class AddMedicineServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/add-medicine.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String productFilePath = getServletContext().getRealPath("/WEB-INF/data/products.txt");
        ProductService productService = new ProductService(productFilePath);

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));
        String expiryDate = request.getParameter("expiryDate");

        Medicine medicine = new Medicine(id, name, price, stock, expiryDate);
        productService.addMedicine(medicine);

        request.setAttribute("message", "Medicine added successfully!");
        request.getRequestDispatcher("/add-medicine.jsp").forward(request, response);
    }
}