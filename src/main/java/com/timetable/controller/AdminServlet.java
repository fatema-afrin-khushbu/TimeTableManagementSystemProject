package com.timetable.controller;

import com.timetable.dao.AdminDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private final AdminDAO adminDAO = new AdminDAO();

    @Override
    protected void doGet(HttpServletRequest request, 
                         HttpServletResponse response) 
                         throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.setAttribute("teachers", adminDAO.getAllTeachers());
        request.setAttribute("classrooms", adminDAO.getAllClassrooms());
        request.setAttribute("courses", adminDAO.getAllCourses());
        request.setAttribute("slots", adminDAO.getAllTimetableSlots());
        request.getRequestDispatcher("admin-dashboard.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            if ("addTeacher".equals(action)) {
                adminDAO.addTeacher(
                    request.getParameter("username"),
                    request.getParameter("password"),
                    request.getParameter("fullName"),
                    request.getParameter("department")
                );
            } else if ("addStudent".equals(action)) {
                adminDAO.addStudent(
                    request.getParameter("username"),
                    request.getParameter("password"),
                    request.getParameter("fullName"),
                    request.getParameter("semester")
                );
            } else if ("addClassroom".equals(action)) {
                adminDAO.addClassroom(
                    request.getParameter("roomNumber"),
                    Integer.parseInt(request.getParameter("capacity"))
                );
            } else if ("addCourse".equals(action)) {
                adminDAO.addCourse(
                    request.getParameter("courseCode"),
                    request.getParameter("courseName"),
                    request.getParameter("semester")
                );
            } else if ("addSlot".equals(action)) {
                adminDAO.addTimetableSlot(
                    request.getParameter("dayOfWeek"),
                    request.getParameter("timeSlot"),
                    Integer.parseInt(request.getParameter("courseId")),
                    Integer.parseInt(request.getParameter("teacherId")),
                    Integer.parseInt(request.getParameter("classroomId"))
                );
            }
            request.setAttribute("successMessage", 
                                 "Operation performed successfully!");
        } catch (SQLException e) {
            request.setAttribute("errorMessage", 
                "Conflict Error: Target entity resource is busy " +
                "or duplicated context details.");
        }
        doGet(request, response);
    }
}