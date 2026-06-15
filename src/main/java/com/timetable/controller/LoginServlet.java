package com.timetable.controller;

import com.timetable.dao.UserDAO;
import com.timetable.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userDAO.authenticate(username, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            if ("ADMIN".equals(user.getRole())) {
                response.sendRedirect("admin");
            } else if ("TEACHER".equals(user.getRole())) {
                response.sendRedirect("teacher");
            } else if ("STUDENT".equals(user.getRole())) {
                response.sendRedirect("student");
            }
        } else {
            request.setAttribute("error", "Invalid credentials. Try again.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}