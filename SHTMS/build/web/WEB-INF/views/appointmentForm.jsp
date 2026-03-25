<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Appointment Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <script>
        function validateForm() {
            var patientId = document.getElementById('patientId').value;
            var doctorId = document.getElementById('doctorId').value;
            var date = document.getElementById('appointmentDate').value;
            var reason = document.getElementById('reason').value.trim();
            if (patientId === '') {
                alert('Please select a patient.');
                return false;
            }
            if (doctorId === '') {
                alert('Please select a doctor.');
                return false;
            }
            if (date === '') {
                alert('Please select a date.');
                return false;
            }
            if (reason === '') {
                alert('Please enter a reason.');
                return false;
            }
            return true;
        }
    </script>
</head>
<body>
    <div class="container">
        <div class="navbar">
            <a href="${pageContext.request.contextPath}/"><i class="fas fa-home"></i> Home</a>
            <a href="${pageContext.request.contextPath}/appointment/"><i class="fas fa-calendar-check"></i> Appointments</a>
        </div>

        <h2><i class="fas fa-${appointment == null ? 'plus' : 'edit'}"></i> ${appointment == null ? 'Schedule Appointment' : 'Edit Appointment'}</h2>

        <form action="${pageContext.request.contextPath}/appointment/${appointment == null ? 'insert' : 'update'}" method="post" onsubmit="return validateForm()">
            <c:if test="${appointment != null}">
                <input type="hidden" name="appointmentId" value="${appointment.appointmentId}"/>
            </c:if>

            <div class="form-group">
                <label for="patientId"><i class="fas fa-user"></i> Patient:</label>
                <select class="form-control" id="patientId" name="patientId" required>
                    <option value="">-- Select Patient --</option>
                    <c:forEach items="${patients}" var="pat">
                        <option value="${pat.patientId}" ${appointment.patientId == pat.patientId ? 'selected' : ''}>${pat.name}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="doctorId"><i class="fas fa-user-md"></i> Doctor:</label>
                <select class="form-control" id="doctorId" name="doctorId" required>
                    <option value="">-- Select Doctor --</option>
                    <c:forEach items="${doctors}" var="doc">
                        <option value="${doc.doctorId}" ${appointment.doctorId == doc.doctorId ? 'selected' : ''}>${doc.name} (${doc.specialty})</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="appointmentDate"><i class="fas fa-calendar-alt"></i> Date:</label>
                <input type="date" class="form-control" id="appointmentDate" name="appointmentDate" value="${appointment.appointmentDate}" required>
            </div>

            <div class="form-group">
                <label for="reason"><i class="fas fa-notes-medical"></i> Reason:</label>
                <textarea class="form-control" id="reason" name="reason" required>${appointment.reason}</textarea>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save</button>
                <a href="${pageContext.request.contextPath}/appointment/" class="btn btn-secondary"><i class="fas fa-times"></i> Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>