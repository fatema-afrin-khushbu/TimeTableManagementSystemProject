<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <h2>Student Timetable Portal: ${sessionScope.user.fullName}</h2>
        <a class="logout-link" href="logout">Logout</a>
    </div>

    <div class="card">
        <h3>Select Academic Batch Group / Semester</h3>
        <form action="student" method="get">
            <div class="form-group" style="display: flex; gap: 10px; align-items: center;">
                <select name="semester" style="max-width: 300px;">
                    <option value="">-- Choose Semester Group --</option>
                    <c:forEach var="sem" items="${semesters}">
                        <option value="${sem}" ${sem eq selectedSemester ? 'selected' : ''}>${sem}</option>
                    </c:forEach>
                </select>
                <button type="submit">Load Timetable</button>
            </div>
        </form>
    </div>

    <c:if test="${not empty selectedSemester}">
        <div class="card">
            <h3>Timetable View for <b>${selectedSemester}</b></h3>
            <table class="timetable-table">
                <thead>
                    <tr>
                        <th>Day</th>
                        <th>Time</th>
                        <th>Course</th>
                        <th>Lecturer / Teacher</th>
                        <th>Location Room</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="slot" items="${slots}">
                        <tr>
                            <td><b>${slot.dayOfWeek}</b></td>
                            <td>${slot.timeSlot}</td>
                            <td><div class="cell-box">${slot.courseCode}: ${slot.courseName}</div></td>
                            <td>${slot.teacherName}</td>
                            <td>${slot.roomNumber}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty slots}">
                        <tr><td colspan="5">No items published for this semester group.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </c:if>
</body>
</html>