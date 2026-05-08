package com.medicalstore.controller;

import com.medicalstore.model.Feedback;
import com.medicalstore.model.User;
import com.medicalstore.service.FeedbackService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    private FeedbackService getFeedbackService(HttpServletRequest request) {
        String feedbackFilePath = request.getServletContext().getRealPath("/WEB-INF/data/feedbacks.txt");
        return new FeedbackService(feedbackFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Feedback> feedbacks = getFeedbackService(request).getAllFeedbacks();
        request.setAttribute("feedbacks", feedbacks);
        request.getRequestDispatcher("/feedback.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User loggedUser = session != null ? (User) session.getAttribute("loggedUser") : null;

        String userId = loggedUser != null ? loggedUser.getId() : "GUEST";

        int rating = Integer.parseInt(request.getParameter("rating"));
        String category = request.getParameter("category");
        String comment = request.getParameter("comment");
        String date = LocalDate.now().toString();

        FeedbackService feedbackService = getFeedbackService(request);

        Feedback feedback = new Feedback(
                feedbackService.generateFeedbackId(),
                userId,
                rating,
                category,
                comment,
                date
        );

        feedbackService.addFeedback(feedback);

        response.sendRedirect("feedback");
    }
}