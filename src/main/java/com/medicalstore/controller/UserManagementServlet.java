package com.medicalstore.controller;

import com.medicalstore.model.User;
import com.medicalstore.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserManagementServlet extends HttpServlet {

    private UserService getUserService(HttpServletRequest request) {
        String userFilePath = request.getServletContext().getRealPath("/WEB-INF/data/users.txt");
        return new UserService(userFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<User> users = getUserService(request).getAllUsers();

        request.setAttribute("users", users);
        request.getRequestDispatcher("/users.jsp").forward(request, response);
    }
}