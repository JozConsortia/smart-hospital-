package shtms.service;

import shtms.dao.AppointmentDAO;
import shtms.model.Appointment;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service layer for Appointment business logic.
 */
public class AppointmentService {
    private static final Logger LOGGER = Logger.getLogger(AppointmentService.class.getName());
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    public List<Appointment> getAllAppointments() throws Exception {
        try {
            return appointmentDAO.getAllAppointments();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve all appointments", e);
            throw e;
        }
    }

    public Appointment getAppointmentById(int id) throws Exception {
        try {
            return appointmentDAO.getAppointmentById(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve appointment ID: " + id, e);
            throw e;
        }
    }

    public void createAppointment(int patientId, int doctorId, LocalDate date, String reason) throws Exception {
        // Business validation
        if (patientId <= 0 || doctorId <= 0) {
            throw new IllegalArgumentException("Invalid patient or doctor ID");
        }
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Appointment date must be today or in the future");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Reason is required");
        }

        Appointment a = new Appointment();
        a.setPatientId(patientId);
        a.setDoctorId(doctorId);
        a.setAppointmentDate(date);
        a.setReason(reason.trim());

        try {
            appointmentDAO.insertAppointment(a);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to create appointment", e);
            throw e;
        }
    }

    public void updateAppointment(int appointmentId, int patientId, int doctorId, LocalDate date, String reason) throws Exception {
        if (appointmentId <= 0) throw new IllegalArgumentException("Invalid appointment ID");
        if (patientId <= 0 || doctorId <= 0) throw new IllegalArgumentException("Invalid patient or doctor ID");
        if (date == null) throw new IllegalArgumentException("Date is required");
        if (reason == null || reason.trim().isEmpty()) throw new IllegalArgumentException("Reason is required");

        Appointment a = new Appointment();
        a.setAppointmentId(appointmentId);
        a.setPatientId(patientId);
        a.setDoctorId(doctorId);
        a.setAppointmentDate(date);
        a.setReason(reason.trim());

        try {
            appointmentDAO.updateAppointment(a);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to update appointment ID: " + appointmentId, e);
            throw e;
        }
    }

    public void deleteAppointment(int id) throws Exception {
        try {
            appointmentDAO.deleteAppointment(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to delete appointment ID: " + id, e);
            throw e;
        }
    }
}