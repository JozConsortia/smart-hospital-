package shtms.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import shtms.controller.base.BaseHttpServlet;
import shtms.service.AppointmentService;
import shtms.service.DoctorService;
import shtms.service.PatientService;
import shtms.util.ViewConstants;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;


public class AppointmentServlet extends BaseHttpServlet {
    private final AppointmentService appointmentService = new AppointmentService();
    private final PatientService patientService = new PatientService();
    private final DoctorService doctorService = new DoctorService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || action.equals("/")) {
                request.setAttribute("appointments", appointmentService.getAllAppointments());
                request.getRequestDispatcher(ViewConstants.APPOINTMENT_LIST).forward(request, response);
            } else if (action.equals("/new")) {
                request.setAttribute("patients", patientService.getAllPatients());
                request.setAttribute("doctors", doctorService.getAllDoctors());
                request.getRequestDispatcher(ViewConstants.APPOINTMENT_FORM).forward(request, response);
            } else if (action.equals("/edit")) {
                Integer id = parseIntParam(request, "id", false);
                if (id == null) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing or invalid ID");
                    return;
                }
                request.setAttribute("appointment", appointmentService.getAppointmentById(id));
                request.setAttribute("patients", patientService.getAllPatients());
                request.setAttribute("doctors", doctorService.getAllDoctors());
                request.getRequestDispatcher(ViewConstants.APPOINTMENT_FORM).forward(request, response);
            } else if (action.equals("/delete")) {
                Integer id = parseIntParam(request, "id", false);
                if (id == null) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing or invalid ID");
                    return;
                }
                appointmentService.deleteAppointment(id);
                response.sendRedirect(request.getContextPath() + "/appointment/");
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
                // Parse parameters with validation
                Integer patientId = parseIntParam(request, "patientId", false);
                Integer doctorId = parseIntParam(request, "doctorId", false);
                String dateStr = request.getParameter("appointmentDate");
                String reason = request.getParameter("reason");

                if (patientId == null || doctorId == null || dateStr == null || dateStr.trim().isEmpty()) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing required fields");
                    return;
                }

                LocalDate appointmentDate;
                try {
                    appointmentDate = LocalDate.parse(dateStr);
                } catch (DateTimeParseException e) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid date format (use yyyy-MM-dd)");
                    return;
                }

                appointmentService.createAppointment(patientId, doctorId, appointmentDate, reason);
                response.sendRedirect(request.getContextPath() + "/appointment/");

            } else if (action.equals("/update")) {
                Integer appointmentId = parseIntParam(request, "appointmentId", false);
                Integer patientId = parseIntParam(request, "patientId", false);
                Integer doctorId = parseIntParam(request, "doctorId", false);
                String dateStr = request.getParameter("appointmentDate");
                String reason = request.getParameter("reason");

                if (appointmentId == null || patientId == null || doctorId == null || dateStr == null || dateStr.trim().isEmpty()) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing required fields");
                    return;
                }

                LocalDate appointmentDate;
                try {
                    appointmentDate = LocalDate.parse(dateStr);
                } catch (DateTimeParseException e) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid date format (use yyyy-MM-dd)");
                    return;
                }

                appointmentService.updateAppointment(appointmentId, patientId, doctorId, appointmentDate, reason);
                response.sendRedirect(request.getContextPath() + "/appointment/");

            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            handleException(request, response, e);
        }
    }
}