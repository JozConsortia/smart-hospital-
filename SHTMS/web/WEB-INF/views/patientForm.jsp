<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Patient Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <script>
        function validateForm() {
            var name = document.getElementById('name').value.trim();
            var dob = document.getElementById('dob').value;
            var gender = document.getElementById('gender').value;
            if (name === '') {
                alert('Patient name is required.');
                return false;
            }
            if (dob === '') {
                alert('Date of birth is required.');
                return false;
            }
            if (gender === '') {
                alert('Please select gender.');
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
            <a href="${pageContext.request.contextPath}/patient/"><i class="fas fa-user"></i> Patients</a>
        </div>

        <h2><i class="fas fa-${patient == null ? 'plus' : 'edit'}"></i> ${patient == null ? 'Add Patient' : 'Edit Patient'}</h2>

        <form action="${pageContext.request.contextPath}/patient/${patient == null ? 'insert' : 'update'}" method="post" onsubmit="return validateForm()">
            <c:if test="${patient != null}">
                <input type="hidden" name="patientId" value="${patient.patientId}"/>
            </c:if>

            <div class="form-group">
                <label for="name"><i class="fas fa-user"></i> Name:</label>
                <input type="text" class="form-control" id="name" name="name" value="${patient.name}" required>
            </div>

            <div class="form-group">
                <label for="dob"><i class="fas fa-calendar-alt"></i> Date of Birth:</label>
                <input type="date" class="form-control" id="dob" name="dob" value="${patient.dob}" required>
            </div>

            <div class="form-group">
                <label for="gender"><i class="fas fa-venus-mars"></i> Gender:</label>
                <select class="form-control" id="gender" name="gender" required>
                    <option value="">-- Select Gender --</option>
                    <option value="Male" ${patient.gender == 'Male' ? 'selected' : ''}>Male</option>
                    <option value="Female" ${patient.gender == 'Female' ? 'selected' : ''}>Female</option>
                    <option value="Other" ${patient.gender == 'Other' ? 'selected' : ''}>Other</option>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save</button>
                <a href="${pageContext.request.contextPath}/patient/" class="btn btn-secondary"><i class="fas fa-times"></i> Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>