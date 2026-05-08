package com.medicalstore.controller;

import com.medicalstore.model.User;
import com.medicalstore.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService getUserService(HttpServletRequest request) {
        String userFilePath =
                request.getServletContext()
                        .getRealPath("/WEB-INF/data/users.txt");

        return new UserService(userFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/register.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        UserService userService = getUserService(request);

        String id = userService.generateNextUserId();
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");



        if (userService.userIdExists(id)) {
            request.setAttribute("error", "User ID already exists.");
            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);
            return;
        }

        if (userService.emailExists(email)) {
            request.setAttribute("error", "Email already registered.");
            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);
            return;
        }

        User user = new User(id, name, email, password, "CUSTOMER");

        userService.registerUser(user);

        request.setAttribute("message",
                "Registration successful! Your User ID is " + id);

        request.getRequestDispatcher("/register.jsp")
                .forward(request, response);
    }

}