<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Department List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="container">
        <div class="navbar">
            <a href="${pageContext.request.contextPath}/"><i class="fas fa-home"></i> Home</a>
            <a href="${pageContext.request.contextPath}/department/" class="active"><i class="fas fa-building"></i> Departments</a>
            <a href="${pageContext.request.contextPath}/doctor/"><i class="fas fa-user-md"></i> Doctors</a>
            <a href="${pageContext.request.contextPath}/patient/"><i class="fas fa-user"></i> Patients</a>
            <a href="${pageContext.request.contextPath}/appointment/"><i class="fas fa-calendar-check"></i> Appointments</a>
            <a href="${pageContext.request.contextPath}/prescription/"><i class="fas fa-prescription"></i> Prescriptions</a>
            <a href="${pageContext.request.contextPath}/medication/"><i class="fas fa-pills"></i> Medications</a>
        </div>

        <h2><i class="fas fa-building"></i> Department Management</h2>
        <a href="${pageContext.request.contextPath}/department/new" class="btn btn-primary"><i class="fas fa-plus"></i> Add New Department</a>

        <div class="table-responsive">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Location</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${departments}" var="d">
                        <tr>
                            <td>${d.deptId}</td>
                            <td>${d.deptName}</td>
                            <td>${d.location}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/department/edit?id=${d.deptId}" class="action-link"><i class="fas fa-edit"></i> Edit</a>
                                <a href="${pageContext.request.contextPath}/department/delete?id=${d.deptId}" class="action-link delete" onclick="return confirm('Delete department ${d.deptName}?')"><i class="fas fa-trash-alt"></i> Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <a href="${pageContext.request.contextPath}/" class="btn btn-secondary mt-4"><i class="fas fa-arrow-left"></i> Back to Home</a>
    </div>
</body>
</html>