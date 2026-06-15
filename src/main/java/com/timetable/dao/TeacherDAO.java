package com.timetable.dao;

import com.timetable.config.DBConnection;
import com.timetable.model.TimetableSlot;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {
    public List<TimetableSlot> getTimetableByTeacherUser(int userId) {
        List<TimetableSlot> list = new ArrayList<>();
        String query = "SELECT ts.*, c.course_name, c.course_code, c.semester, cr.room_number " +
                       "FROM timetable_slots ts " +
                       "JOIN courses c ON ts.course_id = c.id " +
                       "JOIN teachers t ON ts.teacher_id = t.id " +
                       "JOIN classrooms cr ON ts.classroom_id = cr.id " +
                       "WHERE t.user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TimetableSlot slot = new TimetableSlot();
                    slot.setId(rs.getInt("id"));
                    slot.setDayOfWeek(rs.getString("day_of_week"));
                    slot.setTimeSlot(rs.getString("time_slot"));
                    slot.setCourseName(rs.getString("course_name"));
                    slot.setCourseCode(rs.getString("course_code"));
                    slot.setSemester(rs.getString("semester"));
                    slot.setRoomNumber(rs.getString("room_number"));
                    list.add(slot);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}