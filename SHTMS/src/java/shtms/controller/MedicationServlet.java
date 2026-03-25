package shtms.controller;

import shtms.service.MedicationService;
import shtms.model.Medication;
import shtms.util.ViewConstants;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class MedicationServlet extends HttpServlet {
    
    private final MedicationService medicationService = new MedicationService();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || action.equals("/")) {
                request.setAttribute("medications", medicationService.getAllMedications());
                request.getRequestDispatcher(ViewConstants.MEDICATION_LIST).forward(request, response);
            } else if (action.equals("/new")) {
                request.getRequestDispatcher(ViewConstants.MEDICATION_FORM).forward(request, response);
            } else if (action.equals("/edit")) {
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("medication", medicationService.getMedicationById(id));
                request.getRequestDispatcher(ViewConstants.MEDICATION_FORM).forward(request, response);
            } else if (action.equals("/delete")) {
                int id = Integer.parseInt(request.getParameter("id"));
                medicationService.deleteMedication(id);
                response.sendRedirect(request.getContextPath() + "/medication/");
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
                String medName = request.getParameter("medName");
                int stockLevel = Integer.parseInt(request.getParameter("stockLevel"));
                String unit = request.getParameter("unit");
                int reorderLevel = Integer.parseInt(request.getParameter("reorderLevel"));
                medicationService.createMedication(medName, stockLevel, unit, reorderLevel);
                response.sendRedirect(request.getContextPath() + "/medication/");
            } else if (action.equals("/update")) {
                int medId = Integer.parseInt(request.getParameter("medId"));
                String medName = request.getParameter("medName");
                int stockLevel = Integer.parseInt(request.getParameter("stockLevel"));
                String unit = request.getParameter("unit");
                int reorderLevel = Integer.parseInt(request.getParameter("reorderLevel"));
                medicationService.updateMedication(medId, medName, stockLevel, unit, reorderLevel);
                response.sendRedirect(request.getContextPath() + "/medication/");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}