package shtms.controller;

import shtms.service.PrescriptionService;
import shtms.service.PatientService;
import shtms.service.DoctorService;
import shtms.model.Prescription;
import shtms.util.ViewConstants;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class PrescriptionServlet extends HttpServlet {
    
    private final PrescriptionService prescriptionService = new PrescriptionService();
    private final PatientService patientService = new PatientService();
    private final DoctorService doctorService = new DoctorService();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || action.equals("/")) {
                request.setAttribute("prescriptions", prescriptionService.getAllPrescriptions());
                request.getRequestDispatcher(ViewConstants.PRESCRIPTION_LIST).forward(request, response);
            } else if (action.equals("/new")) {
                request.setAttribute("patients", patientService.getAllPatients());
                request.setAttribute("doctors", doctorService.getAllDoctors());
                request.getRequestDispatcher(ViewConstants.PRESCRIPTION_FORM).forward(request, response);
            } else if (action.equals("/edit")) {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("prescription", prescriptionService.getPrescriptionById(id));
                request.setAttribute("patients", patientService.getAllPatients());
                request.setAttribute("doctors", doctorService.getAllDoctors());
                request.getRequestDispatcher(ViewConstants.PRESCRIPTION_FORM).forward(request, response);
            } else if (action.equals("/delete")) {
                int id = Integer.parseInt(request.getParameter("id"));
                prescriptionService.deletePrescription(id);
                response.sendRedirect(request.getContextPath() + "/prescription/");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action.equals("/insert")) {
                int patientId = Integer.parseInt(request.getParameter("patientId"));
                int doctorId = Integer.parseInt(request.getParameter("doctorId"));
                String medication = request.getParameter("medication");
                String dosage = request.getParameter("dosage");
                prescriptionService.createPrescription(patientId, doctorId, medication, dosage);
                response.sendRedirect(request.getContextPath() + "/prescription/");
            } else if (action.equals("/update")) {
                int id = Integer.parseInt(request.getParameter("prescriptionId"));
                int patientId = Integer.parseInt(request.getParameter("patientId"));
                int doctorId = Integer.parseInt(request.getParameter("doctorId"));
                String medication = request.getParameter("medication");
                String dosage = request.getParameter("dosage");
                prescriptionService.updatePrescription(id, patientId, doctorId, medication, dosage);
                response.sendRedirect(request.getContextPath() + "/prescription/");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}