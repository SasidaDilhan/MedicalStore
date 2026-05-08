package com.medicalstore.controller;

import com.medicalstore.service.ReportService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin-dashboard")
public class DashboardServlet extends HttpServlet {

    private ReportService getReportService(HttpServletRequest request) {
        String productFile = request.getServletContext().getRealPath("/WEB-INF/data/products.txt");
        String orderFile = request.getServletContext().getRealPath("/WEB-INF/data/orders.txt");
        String feedbackFile = request.getServletContext().getRealPath("/WEB-INF/data/feedbacks.txt");

        return new ReportService(productFile, orderFile, feedbackFile);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ReportService reportService = getReportService(request);

        request.setAttribute("totalMedicines", reportService.getTotalMedicines());
        request.setAttribute("totalOrders", reportService.getTotalOrders());
        request.setAttribute("totalFeedbacks", reportService.getTotalFeedbacks());
        request.setAttribute("totalRevenue", reportService.getTotalRevenue());
        request.setAttribute("averageRating", reportService.getAverageFeedbackRating());
        request.setAttribute("lowStockCount", reportService.getLowStockCount(10));

        request.getRequestDispatcher("/admin-dashboard.jsp").forward(request, response);
    }
}