package shtms.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import shtms.controller.base.BaseHttpServlet;
import shtms.service.PatientService;
import shtms.util.ViewConstants;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;


public class PatientServlet extends BaseHttpServlet {
    private final PatientService patientService = new PatientService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || action.equals("/")) {
                // List all patients
                request.setAttribute("patients", patientService.getAllPatients());
                request.getRequestDispatcher(ViewConstants.PATIENT_LIST).forward(request, response);

            } else if (action.equals("/new")) {
                // Show empty form
                request.getRequestDispatcher(ViewConstants.PATIENT_FORM).forward(request, response);

            } else if (action.equals("/edit")) {
                // Show form pre-filled with patient data
                Integer id = parseIntParam(request, "id", false);
                if (id == null) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing or invalid patient ID");
                    return;
                }
                request.setAttribute("patient", patientService.getPatientById(id));
                request.getRequestDispatcher(ViewConstants.PATIENT_FORM).forward(request, response);

            } else if (action.equals("/delete")) {
                Integer id = parseIntParam(request, "id", false);
                if (id == null) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing or invalid patient ID");
                    return;
                }
                patientService.deletePatient(id);
                response.sendRedirect(request.getContextPath() + "/patient/");

            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            handleException(request, response, e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action.equals("/insert")) {
                // Create new patient
                String name = request.getParameter("name");
                String dobStr = request.getParameter("dob");
                String gender = request.getParameter("gender");

                // Validate required fields
                if (name == null || name.trim().isEmpty() ||
                    dobStr == null || dobStr.trim().isEmpty() ||
                    gender == null || gender.trim().isEmpty()) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "All fields are required");
                    return;
                }

                // Parse date
                LocalDate dob;
                try {
                    dob = LocalDate.parse(dobStr); // expects yyyy-MM-dd
                } catch (DateTimeParseException e) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid date format. Use yyyy-MM-dd");
                    return;
                }

                patientService.createPatient(name, dob, gender);
                response.sendRedirect(request.getContextPath() + "/patient/");

            } else if (action.equals("/update")) {
                // Update existing patient
                Integer patientId = parseIntParam(request, "patientId", false);
                String name = request.getParameter("name");
                String dobStr = request.getParameter("dob");
                String gender = request.getParameter("gender");

                if (patientId == null) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing patient ID");
                    return;
                }
                if (name == null || name.trim().isEmpty() ||
                    dobStr == null || dobStr.trim().isEmpty() ||
                    gender == null || gender.trim().isEmpty()) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "All fields are required");
                    return;
                }

                LocalDate dob;
                try {
                    dob = LocalDate.parse(dobStr);
                } catch (DateTimeParseException e) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid date format. Use yyyy-MM-dd");
                    return;
                }

                patientService.updatePatient(patientId, name, dob, gender);
                response.sendRedirect(request.getContextPath() + "/patient/");

            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            handleException(request, response, e);
        }
    }
}