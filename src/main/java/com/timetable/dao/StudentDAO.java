package com.timetable.dao;

import com.timetable.config.DBConnection;
import com.timetable.model.TimetableSlot;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public List<String> getUniqueSemesters() {
        List<String> list = new ArrayList<>();
        String query = "SELECT DISTINCT semester FROM courses";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(rs.getString("semester"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<TimetableSlot> getTimetableBySemester(String semester) {
        List<TimetableSlot> list = new ArrayList<>();
        String query = "SELECT ts.*, c.course_name, c.course_code, c.semester, u.full_name AS teacher_name, cr.room_number " +
                       "FROM timetable_slots ts " +
                       "JOIN courses c ON ts.course_id = c.id " +
                       "JOIN teachers t ON ts.teacher_id = t.id " +
                       "JOIN users u ON t.user_id = u.id " +
                       "JOIN classrooms cr ON ts.classroom_id = cr.id " +
                       "WHERE c.semester = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, semester);
            try (ResultSet rs = ps.executeQuery()) {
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
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}