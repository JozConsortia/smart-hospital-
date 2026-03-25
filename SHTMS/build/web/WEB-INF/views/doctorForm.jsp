<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Doctor Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <script>
        function validateForm() {
            var name = document.getElementById('name').value.trim();
            var specialty = document.getElementById('specialty').value.trim();
            var deptId = document.getElementById('deptId').value;
            if (name === '') {
                alert('Doctor name is required.');
                return false;
            }
            if (specialty === '') {
                alert('Specialty is required.');
                return false;
            }
            if (deptId === '') {
                alert('Please select a department.');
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
            <a href="${pageContext.request.contextPath}/doctor/"><i class="fas fa-user-md"></i> Doctors</a>
        </div>

        <h2><i class="fas fa-${doctor == null ? 'plus' : 'edit'}"></i> ${doctor == null ? 'Add Doctor' : 'Edit Doctor'}</h2>

        <form action="${pageContext.request.contextPath}/doctor/${doctor == null ? 'insert' : 'update'}" method="post" onsubmit="return validateForm()">
            <c:if test="${doctor != null}">
                <input type="hidden" name="doctorId" value="${doctor.doctorId}"/>
            </c:if>

            <div class="form-group">
                <label for="name"><i class="fas fa-user"></i> Name:</label>
                <input type="text" class="form-control" id="name" name="name" value="${doctor.name}" required>
            </div>

            <div class="form-group">
                <label for="specialty"><i class="fas fa-stethoscope"></i> Specialty:</label>
                <input type="text" class="form-control" id="specialty" name="specialty" value="${doctor.specialty}" required>
            </div>

            <div class="form-group">
                <label for="deptId"><i class="fas fa-building"></i> Department:</label>
                <select class="form-control" id="deptId" name="deptId" required>
                    <option value="">-- Select Department --</option>
                    <c:forEach items="${departments}" var="dept">
                        <option value="${dept.deptId}" ${doctor.deptId == dept.deptId ? 'selected' : ''}>${dept.deptName}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save</button>
                <a href="${pageContext.request.contextPath}/doctor/" class="btn btn-secondary"><i class="fas fa-times"></i> Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>