package shtms.service;

import shtms.dao.PrescriptionDAO;
import shtms.model.Prescription;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PrescriptionService {
    private static final Logger LOGGER = Logger.getLogger(PrescriptionService.class.getName());
    private final PrescriptionDAO prescriptionDAO = new PrescriptionDAO();

    public List<Prescription> getAllPrescriptions() throws Exception {
        try {
            return prescriptionDAO.getAllPrescriptions();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve all prescriptions", e);
            throw e;
        }
    }

    public Prescription getPrescriptionById(int id) throws Exception {
        try {
            return prescriptionDAO.getPrescriptionById(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve prescription ID: " + id, e);
            throw e;
        }
    }

    public void createPrescription(int patientId, int doctorId, String medication, String dosage) throws Exception {
        // Basic validation
        if (patientId <= 0) throw new IllegalArgumentException("Invalid patient ID");
        if (doctorId <= 0) throw new IllegalArgumentException("Invalid doctor ID");
        if (medication == null || medication.trim().isEmpty()) throw new IllegalArgumentException("Medication is required");

        Prescription p = new Prescription();
        p.setPatientId(patientId);
        p.setDoctorId(doctorId);
        p.setMedication(medication.trim());
        p.setDosage(dosage != null ? dosage.trim() : null);

        try {
            prescriptionDAO.insertPrescription(p);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to create prescription", e);
            throw e;
        }
    }

    public void updatePrescription(int id, int patientId, int doctorId, String medication, String dosage) throws Exception {
        if (id <= 0) throw new IllegalArgumentException("Invalid prescription ID");
        if (patientId <= 0) throw new IllegalArgumentException("Invalid patient ID");
        if (doctorId <= 0) throw new IllegalArgumentException("Invalid doctor ID");
        if (medication == null || medication.trim().isEmpty()) throw new IllegalArgumentException("Medication is required");

        Prescription p = new Prescription();
        p.setPrescriptionId(id);
        p.setPatientId(patientId);
        p.setDoctorId(doctorId);
        p.setMedication(medication.trim());
        p.setDosage(dosage != null ? dosage.trim() : null);

        try {
            prescriptionDAO.updatePrescription(p);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to update prescription ID: " + id, e);
            throw e;
        }
    }

    public void deletePrescription(int id) throws Exception {
        try {
            prescriptionDAO.deletePrescription(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to delete prescription ID: " + id, e);
            throw e;
        }
    }
}