<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Prescription Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <script>
        function validateForm() {
            var patientId = document.getElementById('patientId').value;
            var doctorId = document.getElementById('doctorId').value;
            var medication = document.getElementById('medication').value.trim();
            if (patientId === '') {
                alert('Please select a patient.');
                return false;
            }
            if (doctorId === '') {
                alert('Please select a doctor.');
                return false;
            }
            if (medication === '') {
                alert('Medication is required.');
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
            <a href="${pageContext.request.contextPath}/prescription/"><i class="fas fa-prescription"></i> Prescriptions</a>
        </div>

        <h2><i class="fas fa-${prescription == null ? 'plus' : 'edit'}"></i> ${prescription == null ? 'Add Prescription' : 'Edit Prescription'}</h2>

        <form action="${pageContext.request.contextPath}/prescription/${prescription == null ? 'insert' : 'update'}" method="post" onsubmit="return validateForm()">
            <c:if test="${prescription != null}">
                <input type="hidden" name="prescriptionId" value="${prescription.prescriptionId}"/>
            </c:if>

            <div class="form-group">
                <label for="patientId"><i class="fas fa-user"></i> Patient:</label>
                <select class="form-control" id="patientId" name="patientId" required>
                    <option value="">-- Select Patient --</option>
                    <c:forEach items="${patients}" var="pat">
                        <option value="${pat.patientId}" ${prescription.patientId == pat.patientId ? 'selected' : ''}>${pat.name}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="doctorId"><i class="fas fa-user-md"></i> Doctor:</label>
                <select class="form-control" id="doctorId" name="doctorId" required>
                    <option value="">-- Select Doctor --</option>
                    <c:forEach items="${doctors}" var="doc">
                        <option value="${doc.doctorId}" ${prescription.doctorId == doc.doctorId ? 'selected' : ''}>${doc.name} (${doc.specialty})</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="medication"><i class="fas fa-pills"></i> Medication:</label>
                <input type="text" class="form-control" id="medication" name="medication" value="${prescription.medication}" required>
            </div>

            <div class="form-group">
                <label for="dosage"><i class="fas fa-syringe"></i> Dosage:</label>
                <input type="text" class="form-control" id="dosage" name="dosage" value="${prescription.dosage}">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save</button>
                <a href="${pageContext.request.contextPath}/prescription/" class="btn btn-secondary"><i class="fas fa-times"></i> Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>