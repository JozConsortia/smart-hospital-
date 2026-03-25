<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Department Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <script>
        function validateForm() {
            var name = document.getElementById('deptName').value.trim();
            if (name === '') {
                alert('Department name is required.');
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
            <a href="${pageContext.request.contextPath}/department/"><i class="fas fa-building"></i> Departments</a>
        </div>

        <h2><i class="fas fa-${department == null ? 'plus' : 'edit'}"></i> ${department == null ? 'Add Department' : 'Edit Department'}</h2>

        <form action="${pageContext.request.contextPath}/department/${department == null ? 'insert' : 'update'}" method="post" onsubmit="return validateForm()">
            <c:if test="${department != null}">
                <input type="hidden" name="deptId" value="${department.deptId}"/>
            </c:if>

            <div class="form-group">
                <label for="deptName"><i class="fas fa-tag"></i> Department Name:</label>
                <input type="text" class="form-control" id="deptName" name="deptName" value="${department.deptName}" required>
            </div>

            <div class="form-group">
                <label for="location"><i class="fas fa-map-marker-alt"></i> Location:</label>
                <input type="text" class="form-control" id="location" name="location" value="${department.location}">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save</button>
                <a href="${pageContext.request.contextPath}/department/" class="btn btn-secondary"><i class="fas fa-times"></i> Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>