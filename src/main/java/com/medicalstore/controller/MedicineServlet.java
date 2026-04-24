package com.medicalstore.controller;

import com.medicalstore.model.Medicine;
import com.medicalstore.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/medicines")
public class MedicineServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String productFilePath = getServletContext().getRealPath("/WEB-INF/data/products.txt");
        ProductService productService = new ProductService(productFilePath);

        List<Medicine> medicines = productService.getAllMedicines();
        request.setAttribute("medicines", medicines);
        request.getRequestDispatcher("/medicines.jsp").forward(request, response);
    }
}