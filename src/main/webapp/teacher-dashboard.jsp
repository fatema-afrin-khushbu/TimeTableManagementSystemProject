<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Teacher Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <h2>Teacher Duty Schedule: ${sessionScope.user.fullName}</h2>
        <a class="logout-link" href="logout">Logout</a>
    </div>

    <div class="card">
        <h3>Your Current Week Layout (Friday - Tuesday)</h3>
        <table class="timetable-table">
            <thead>
                <tr>
                    <th>Day</th>
                    <th>Time</th>
                    <th>Assigned Course & Code</th>
                    <th>Room Assigned</th>
                    <th>Target Audience Group</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="slot" items="${slots}">
                    <tr>
                        <td><b>${slot.dayOfWeek}</b></td>
                        <td>${slot.timeSlot}</td>
                        <td><div class="cell-box">${slot.courseCode} - ${slot.courseName}</div></td>
                        <td>${slot.roomNumber}</td>
                        <td>${slot.semester}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty slots}">
                    <tr><td colspan="5">No teaching slots allocated for you this week.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>