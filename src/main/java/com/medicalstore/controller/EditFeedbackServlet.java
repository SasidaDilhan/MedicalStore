package com.medicalstore.controller;

import com.medicalstore.model.Feedback;
import com.medicalstore.service.FeedbackService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/edit-feedback")
public class EditFeedbackServlet extends HttpServlet {

    private FeedbackService getFeedbackService(HttpServletRequest request) {
        String feedbackFilePath = request.getServletContext().getRealPath("/WEB-INF/data/feedbacks.txt");
        return new FeedbackService(feedbackFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        Feedback feedback = getFeedbackService(request).getFeedbackById(id);
        request.setAttribute("feedback", feedback);

        request.getRequestDispatcher("/edit-feedback.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String feedbackId = request.getParameter("feedbackId");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String category = request.getParameter("category");
        String comment = request.getParameter("comment");

        getFeedbackService(request).updateFeedback(feedbackId, rating, category, comment);

        response.sendRedirect("feedback");
    }
}