package com.medicalstore.controller;

import com.medicalstore.service.SupplierService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/supplier-action")
public class SupplierActionServlet extends HttpServlet {

    private SupplierService getSupplierService(HttpServletRequest request) {
        String supplierFilePath = request.getServletContext().getRealPath("/WEB-INF/data/suppliers.txt");
        return new SupplierService(supplierFilePath);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String supplierId = request.getParameter("supplierId");

        if ("delete".equals(action)) {
            getSupplierService(request).deleteSupplier(supplierId);
        }

        response.sendRedirect("suppliers");
    }
}