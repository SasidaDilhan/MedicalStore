package com.medicalstore.controller;

import com.medicalstore.service.FeedbackService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/feedback-action")
public class FeedbackActionServlet extends HttpServlet {

    private FeedbackService getFeedbackService(HttpServletRequest request) {
        String feedbackFilePath = request.getServletContext().getRealPath("/WEB-INF/data/feedbacks.txt");
        return new FeedbackService(feedbackFilePath);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String feedbackId = request.getParameter("feedbackId");

        FeedbackService feedbackService = getFeedbackService(request);

        if ("update".equals(action)) {
            int rating = Integer.parseInt(request.getParameter("rating"));
            String category = request.getParameter("category");
            String comment = request.getParameter("comment");

            feedbackService.updateFeedback(feedbackId, rating, category, comment);
        }

        if ("delete".equals(action)) {
            feedbackService.deleteFeedback(feedbackId);
        }

        response.sendRedirect("feedback");
    }
}