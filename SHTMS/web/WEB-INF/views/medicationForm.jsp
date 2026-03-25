<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Medication Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <script>
        function validateForm() {
            var medName = document.getElementById('medName').value.trim();
            var stockLevel = document.getElementById('stockLevel').value;
            if (medName === '') {
                alert('Medication name is required.');
                return false;
            }
            if (stockLevel === '' || isNaN(stockLevel) || parseInt(stockLevel) < 0) {
                alert('Stock level must be a non-negative number.');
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
            <a href="${pageContext.request.contextPath}/medication/"><i class="fas fa-pills"></i> Medications</a>
        </div>

        <h2><i class="fas fa-${medication == null ? 'plus' : 'edit'}"></i> ${medication == null ? 'Add Medication' : 'Edit Medication'}</h2>

        <form action="${pageContext.request.contextPath}/medication/${medication == null ? 'insert' : 'update'}" method="post" onsubmit="return validateForm()">
            <c:if test="${medication != null}">
                <input type="hidden" name="medId" value="${medication.medId}"/>
            </c:if>

            <div class="form-group">
                <label for="medName"><i class="fas fa-capsules"></i> Medication Name:</label>
                <input type="text" class="form-control" id="medName" name="medName" value="${medication.medName}" required>
            </div>

            <div class="form-group">
                <label for="stockLevel"><i class="fas fa-boxes"></i> Stock Level:</label>
                <input type="number" class="form-control" id="stockLevel" name="stockLevel" value="${medication.stockLevel}" min="0" required>
            </div>

            <div class="form-group">
                <label for="unit"><i class="fas fa-balance-scale"></i> Unit:</label>
                <input type="text" class="form-control" id="unit" name="unit" value="${medication.unit}" placeholder="e.g., tablets, ml">
            </div>

            <div class="form-group">
                <label for="reorderLevel"><i class="fas fa-exclamation-triangle"></i> Reorder Level:</label>
                <input type="number" class="form-control" id="reorderLevel" name="reorderLevel" value="${medication.reorderLevel}" min="0">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save</button>
                <a href="${pageContext.request.contextPath}/medication/" class="btn btn-secondary"><i class="fas fa-times"></i> Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>