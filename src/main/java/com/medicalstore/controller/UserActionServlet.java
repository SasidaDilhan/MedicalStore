package com.medicalstore.controller;

import com.medicalstore.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/user-action")
public class UserActionServlet extends HttpServlet {

    private UserService getUserService(HttpServletRequest request) {
        String userFilePath = request.getServletContext().getRealPath("/WEB-INF/data/users.txt");
        return new UserService(userFilePath);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String userId = request.getParameter("userId");

        if ("delete".equals(action)) {
            getUserService(request).deleteUser(userId);
        }

        response.sendRedirect("users");
    }
}