<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Smart Hospital & Telemedicine Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="container">
        <div class="navbar">
            <a href="index.jsp" class="active"><i class="fas fa-home"></i> Home</a>
            <a href="${pageContext.request.contextPath}/department/"><i class="fas fa-building"></i> Departments</a>
            <a href="${pageContext.request.contextPath}/doctor/"><i class="fas fa-user-md"></i> Doctors</a>
            <a href="${pageContext.request.contextPath}/patient/"><i class="fas fa-user"></i> Patients</a>
            <a href="${pageContext.request.contextPath}/appointment/"><i class="fas fa-calendar-check"></i> Appointments</a>
            <a href="${pageContext.request.contextPath}/prescription/"><i class="fas fa-prescription"></i> Prescriptions</a>
            <a href="${pageContext.request.contextPath}/medication/"><i class="fas fa-pills"></i> Medications</a>
        </div>

        <h1><i class="fas fa-hospital"></i> Welcome to SHTMS</h1>
        <p class="lead">Select a module to manage:</p>

        <div class="card-grid">
            <a href="${pageContext.request.contextPath}/department/" class="card">
                <i class="fas fa-building"></i>
                <h3>Departments</h3>
            </a>
            <a href="${pageContext.request.contextPath}/doctor/" class="card">
                <i class="fas fa-user-md"></i>
                <h3>Doctors</h3>
            </a>
            <a href="${pageContext.request.contextPath}/patient/" class="card">
                <i class="fas fa-user-injured"></i>
                <h3>Patients</h3>
            </a>
            <a href="${pageContext.request.contextPath}/appointment/" class="card">
                <i class="fas fa-calendar-check"></i>
                <h3>Appointments</h3>
            </a>
            <a href="${pageContext.request.contextPath}/prescription/" class="card">
                <i class="fas fa-prescription"></i>
                <h3>Prescriptions</h3>
            </a>
            <a href="${pageContext.request.contextPath}/medication/" class="card">
                <i class="fas fa-pills"></i>
                <h3>Medications</h3>
            </a>
        </div>
    </div>
</body>
</html>