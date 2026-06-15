package com.timetable.controller;

import com.timetable.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String selectedSemester = request.getParameter("semester");
        request.setAttribute("semesters", studentDAO.getUniqueSemesters());
        
        if (selectedSemester != null && !selectedSemester.isEmpty()) {
            request.setAttribute("slots", studentDAO.getTimetableBySemester(selectedSemester));
            request.setAttribute("selectedSemester", selectedSemester);
        }
        
        request.getRequestDispatcher("student-dashboard.jsp").forward(request, response);
    }
}