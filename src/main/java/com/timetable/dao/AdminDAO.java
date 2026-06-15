package com.timetable.dao;

import com.timetable.config.DBConnection;
import com.timetable.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    public void addTeacher(String username, String password, 
                           String fullName, String department) throws SQLException {
        String insertUser = "INSERT INTO users (username, password, role, full_name) " +
                            "VALUES (?, ?, 'TEACHER', ?)";
        String insertTeacher = "INSERT INTO teachers (user_id, department) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psUser = conn.prepareStatement(
                    insertUser, Statement.RETURN_GENERATED_KEYS)) {
                psUser.setString(1, username);
                psUser.setString(2, password);
                psUser.setString(3, fullName);
                psUser.executeUpdate();

                int userId = 0;
                try (ResultSet rs = psUser.getGeneratedKeys()) {
                    if (rs.next()) userId = rs.getInt(1);
                }

                try (PreparedStatement psTeacher = conn.prepareStatement(insertTeacher)) {
                    psTeacher.setInt(1, userId);
                    psTeacher.setString(2, department);
                    psTeacher.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    // ✅ NEW: Add Student
    public void addStudent(String username, String password,
                           String fullName, String semester) throws SQLException {
        String insertUser = "INSERT INTO users (username, password, role, full_name) " +
                            "VALUES (?, ?, 'STUDENT', ?)";
        String insertStudent = "INSERT INTO students (user_id, semester) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psUser = conn.prepareStatement(
                    insertUser, Statement.RETURN_GENERATED_KEYS)) {
                psUser.setString(1, username);
                psUser.setString(2, password);
                psUser.setString(3, fullName);
                psUser.executeUpdate();

                int userId = 0;
                try (ResultSet rs = psUser.getGeneratedKeys()) {
                    if (rs.next()) userId = rs.getInt(1);
                }

                try (PreparedStatement psStudent = conn.prepareStatement(insertStudent)) {
                    psStudent.setInt(1, userId);
                    psStudent.setString(2, semester);
                    psStudent.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Teacher> getAllTeachers() {
        List<Teacher> list = new ArrayList<>();
        String query = "SELECT t.id, t.user_id, u.full_name, t.department " +
                       "FROM teachers t JOIN users u ON t.user_id = u.id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Teacher(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getString("full_name"),
                    rs.getString("department")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void addClassroom(String roomNumber, int capacity) throws SQLException {
        String query = "INSERT INTO classrooms (room_number, capacity) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, roomNumber);
            ps.setInt(2, capacity);
            ps.executeUpdate();
        }
    }

    public List<Classroom> getAllClassrooms() {
        List<Classroom> list = new ArrayList<>();
        String query = "SELECT * FROM classrooms";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Classroom(
                    rs.getInt("id"),
                    rs.getString("room_number"),
                    rs.getInt("capacity")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void addCourse(String courseCode, String courseName, 
                          String semester) throws SQLException {
        String query = "INSERT INTO courses (course_code, course_name, semester) " +
                       "VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, courseCode);
            ps.setString(2, courseName);
            ps.setString(3, semester);
            ps.executeUpdate();
        }
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        String query = "SELECT * FROM courses";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Course(
                    rs.getInt("id"),
                    rs.getString("course_code"),
                    rs.getString("course_name"),
                    rs.getString("semester")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void addTimetableSlot(String day, String time, int courseId,
                                  int teacherId, int classroomId) throws SQLException {
        String query = "INSERT INTO timetable_slots " +
                       "(day_of_week, time_slot, course_id, teacher_id, classroom_id) " +
                       "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, day);
            ps.setString(2, time);
            ps.setInt(3, courseId);
            ps.setInt(4, teacherId);
            ps.setInt(5, classroomId);
            ps.executeUpdate();
        }
    }

    public List<TimetableSlot> getAllTimetableSlots() {
        List<TimetableSlot> list = new ArrayList<>();
        String query = "SELECT ts.*, c.course_name, c.course_code, c.semester, " +
                       "u.full_name AS teacher_name, cr.room_number " +
                       "FROM timetable_slots ts " +
                       "JOIN courses c ON ts.course_id = c.id " +
                       "JOIN teachers t ON ts.teacher_id = t.id " +
                       "JOIN users u ON t.user_id = u.id " +
                       "JOIN classrooms cr ON ts.classroom_id = cr.id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                TimetableSlot slot = new TimetableSlot();
                slot.setId(rs.getInt("id"));
                slot.setDayOfWeek(rs.getString("day_of_week"));
                slot.setTimeSlot(rs.getString("time_slot"));
                slot.setCourseName(rs.getString("course_name"));
                slot.setCourseCode(rs.getString("course_code"));
                slot.setSemester(rs.getString("semester"));
                slot.setTeacherName(rs.getString("teacher_name"));
                slot.setRoomNumber(rs.getString("room_number"));
                list.add(slot);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}