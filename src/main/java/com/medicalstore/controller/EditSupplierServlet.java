package com.medicalstore.controller;

import com.medicalstore.model.Supplier;
import com.medicalstore.service.SupplierService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/edit-supplier")
public class EditSupplierServlet extends HttpServlet {

    private SupplierService getSupplierService(HttpServletRequest request) {
        String supplierFilePath = request.getServletContext().getRealPath("/WEB-INF/data/suppliers.txt");
        return new SupplierService(supplierFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        Supplier supplier = getSupplierService(request).getSupplierById(id);

        request.setAttribute("supplier", supplier);
        request.getRequestDispatcher("/edit-supplier.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String company = request.getParameter("company");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        getSupplierService(request).updateSupplier(id, name, company, phone, email);

        response.sendRedirect("suppliers");
    }
}