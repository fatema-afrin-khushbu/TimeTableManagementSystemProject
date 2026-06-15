<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="navbar">
        <h2>Admin Portal: ${sessionScope.user.fullName}</h2>
        <a class="logout-link" href="logout">Logout</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <div class="dashboard-grid">
        <div>

            <!-- Add Teacher -->
            <div class="card">
                <h3>Add Teacher</h3>
                <form action="admin" method="post">
                    <input type="hidden" name="action" value="addTeacher">
                    <div class="form-group">
                        <label>Username</label>
                        <input type="text" name="username" required>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" required>
                    </div>
                    <div class="form-group">
                        <label>Full Name</label>
                        <input type="text" name="fullName" required>
                    </div>
                    <div class="form-group">
                        <label>Department</label>
                        <input type="text" name="department" required>
                    </div>
                    <button type="submit">Save Teacher</button>
                </form>
            </div>

            <!-- Add Student -->
            <div class="card">
                <h3>Add Student</h3>
                <form action="admin" method="post">
                    <input type="hidden" name="action" value="addStudent">
                    <div class="form-group">
                        <label>Username</label>
                        <input type="text" name="username" required>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" required>
                    </div>
                    <div class="form-group">
                        <label>Full Name</label>
                        <input type="text" name="fullName" required>
                    </div>
                    <div class="form-group">
                        <label>Semester Group</label>
                        <input type="text" name="semester" 
                               placeholder="e.g. Semester 1" required>
                    </div>
                    <button type="submit">Save Student</button>
                </form>
            </div>

            <!-- Add Classroom -->
            <div class="card">
                <h3>Add Classroom</h3>
                <form action="admin" method="post">
                    <input type="hidden" name="action" value="addClassroom">
                    <div class="form-group">
                        <label>Room Number</label>
                        <input type="text" name="roomNumber" required>
                    </div>
                    <div class="form-group">
                        <label>Capacity</label>
                        <input type="number" name="capacity" required>
                    </div>
                    <button type="submit">Save Classroom</button>
                </form>
            </div>

            <!-- Add Course -->
            <div class="card">
                <h3>Add Course</h3>
                <form action="admin" method="post">
                    <input type="hidden" name="action" value="addCourse">
                    <div class="form-group">
                        <label>Course Code</label>
                        <input type="text" name="courseCode" required>
                    </div>
                    <div class="form-group">
                        <label>Course Name</label>
                        <input type="text" name="courseName" required>
                    </div>
                    <div class="form-group">
                        <label>Semester Group</label>
                        <input type="text" name="semester" 
                               placeholder="e.g. Semester 1" required>
                    </div>
                    <button type="submit">Save Course</button>
                </form>
            </div>

        </div>

        <div>
            <!-- Schedule Timetable Slot -->
            <div class="card">
                <h3>Schedule Timetable Slot</h3>
                <form action="admin" method="post">
                    <input type="hidden" name="action" value="addSlot">
                    <div class="form-group">
                        <label>Day of Week</label>
                        <select name="dayOfWeek">
                            <option>Friday</option>
                            <option>Saturday</option>
                            <option>Sunday</option>
                            <option>Monday</option>
                            <option>Tuesday</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Time Slot</label>
                        <select name="timeSlot">
                            <option>09:00-10:00</option>
                            <option>10:00-11:00</option>
                            <option>11:00-12:00</option>
                            <option>12:00-13:00</option>
                            <option>14:00-15:00</option>
                            <option>15:00-16:00</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Course</label>
                        <select name="courseId">
                            <c:forEach var="c" items="${courses}">
                                <option value="${c.id}">
                                    ${c.courseCode} - ${c.courseName}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Teacher</label>
                        <select name="teacherId">
                            <c:forEach var="t" items="${teachers}">
                                <option value="${t.id}">${t.fullName}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Classroom Room</label>
                        <select name="classroomId">
                            <c:forEach var="r" items="${classrooms}">
                                <option value="${r.id}">${r.roomNumber}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <button type="submit">Publish Slot</button>
                </form>
            </div>

            <!-- Timetable Table -->
            <h3>Master Live Scheduled Track</h3>
            <table class="timetable-table">
                <thead>
                    <tr>
                        <th>Day</th>
                        <th>Time</th>
                        <th>Course</th>
                        <th>Teacher</th>
                        <th>Room</th>
                        <th>Target Group</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="slot" items="${slots}">
                        <tr>
                            <td><b>${slot.dayOfWeek}</b></td>
                            <td>${slot.timeSlot}</td>
                            <td>
                                <div class="cell-box">
                                    ${slot.courseCode}: ${slot.courseName}
                                </div>
                            </td>
                            <td>${slot.teacherName}</td>
                            <td>${slot.roomNumber}</td>
                            <td>${slot.semester}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>