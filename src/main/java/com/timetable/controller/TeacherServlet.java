package com.timetable.controller;

import com.timetable.dao.TeacherDAO;
import com.timetable.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/teacher")
public class TeacherServlet extends HttpServlet {
    private final TeacherDAO teacherDAO = new TeacherDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User loggedInUser = (User) session.getAttribute("user");
        request.setAttribute("slots", teacherDAO.getTimetableByTeacherUser(loggedInUser.getId()));
        request.getRequestDispatcher("teacher-dashboard.jsp").forward(request, response);
    }
}