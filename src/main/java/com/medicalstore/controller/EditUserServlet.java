package com.medicalstore.controller;

import com.medicalstore.model.User;
import com.medicalstore.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/edit-user")
public class EditUserServlet extends HttpServlet {

    private UserService getUserService(HttpServletRequest request) {
        String userFilePath = request.getServletContext().getRealPath("/WEB-INF/data/users.txt");
        return new UserService(userFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        User user = getUserService(request).getUserById(id);

        request.setAttribute("userData", user);
        request.getRequestDispatcher("/edit-user.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        getUserService(request).updateUser(id, name, email, password, role);

        response.sendRedirect("users");
    }
}