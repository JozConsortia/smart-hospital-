package shtms.service;

import shtms.dao.PatientDAO;
import shtms.model.Patient;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service layer for Patient business logic.
 */
public class PatientService {
    private static final Logger LOGGER = Logger.getLogger(PatientService.class.getName());
    private final PatientDAO patientDAO = new PatientDAO();

    /**
     * Retrieves all patients.
     *
     * @return List of Patient objects
     * @throws Exception if database error occurs
     */
    public List<Patient> getAllPatients() throws Exception {
        try {
            return patientDAO.getAllPatients();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve all patients", e);
            throw e;
        }
    }

    /**
     * Retrieves a patient by ID.
     *
     * @param id patient ID
     * @return Patient object or null if not found
     * @throws Exception if database error occurs
     */
    public Patient getPatientById(int id) throws Exception {
        try {
            return patientDAO.getPatientById(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve patient ID: " + id, e);
            throw e;
        }
    }

    /**
     * Creates a new patient.
     *
     * @param name   patient's full name
     * @param dob    date of birth (must be in the past)
     * @param gender patient's gender
     * @throws Exception if validation fails or database error occurs
     */
    public void createPatient(String name, LocalDate dob, String gender) throws Exception {
        // Business validation
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name is required");
        }
        if (dob == null) {
            throw new IllegalArgumentException("Date of birth is required");
        }
        if (dob.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date of birth cannot be in the future");
        }
        if (gender == null || gender.trim().isEmpty()) {
            throw new IllegalArgumentException("Gender is required");
        }

        Patient p = new Patient();
        p.setName(name.trim());
        p.setDob(dob);
        p.setGender(gender.trim());

        try {
            patientDAO.insertPatient(p);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to create patient", e);
            throw e;
        }
    }

    /**
     * Updates an existing patient.
     *
     * @param patientId patient ID
     * @param name      patient's full name
     * @param dob       date of birth (must be in the past)
     * @param gender    patient's gender
     * @throws Exception if validation fails or database error occurs
     */
    public void updatePatient(int patientId, String name, LocalDate dob, String gender) throws Exception {
        if (patientId <= 0) {
            throw new IllegalArgumentException("Invalid patient ID");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name is required");
        }
        if (dob == null) {
            throw new IllegalArgumentException("Date of birth is required");
        }
        if (dob.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date of birth cannot be in the future");
        }
        if (gender == null || gender.trim().isEmpty()) {
            throw new IllegalArgumentException("Gender is required");
        }

        Patient p = new Patient();
        p.setPatientId(patientId);
        p.setName(name.trim());
        p.setDob(dob);
        p.setGender(gender.trim());

        try {
            patientDAO.updatePatient(p);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to update patient ID: " + patientId, e);
            throw e;
        }
    }

    /**
     * Deletes a patient by ID.
     *
     * @param id patient ID
     * @throws Exception if database error occurs
     */
    public void deletePatient(int id) throws Exception {
        try {
            patientDAO.deletePatient(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to delete patient ID: " + id, e);
            throw e;
        }
    }
}