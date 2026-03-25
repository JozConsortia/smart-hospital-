package shtms.service;

import shtms.dao.DoctorDAO;
import shtms.model.Doctor;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service layer for Doctor business logic.
 */
public class DoctorService {
    private static final Logger LOGGER = Logger.getLogger(DoctorService.class.getName());
    private final DoctorDAO doctorDAO = new DoctorDAO();

    /**
     * Retrieves all doctors.
     *
     * @return List of Doctor objects
     * @throws Exception if database error occurs
     */
    public List<Doctor> getAllDoctors() throws Exception {
        try {
            return doctorDAO.getAllDoctors();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve all doctors", e);
            throw e;
        }
    }

    /**
     * Retrieves a doctor by ID.
     *
     * @param id doctor ID
     * @return Doctor object or null if not found
     * @throws Exception if database error occurs
     */
    public Doctor getDoctorById(int id) throws Exception {
        try {
            return doctorDAO.getDoctorById(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve doctor ID: " + id, e);
            throw e;
        }
    }

    /**
     * Creates a new doctor.
     *
     * @param name      doctor's full name
     * @param specialty doctor's specialty
     * @param deptId    department ID
     * @throws Exception if validation fails or database error occurs
     */
    public void createDoctor(String name, String specialty, int deptId) throws Exception {
        // Business validation
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor name is required");
        }
        if (specialty == null || specialty.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialty is required");
        }
        if (deptId <= 0) {
            throw new IllegalArgumentException("Valid department ID is required");
        }

        Doctor d = new Doctor();
        d.setName(name.trim());
        d.setSpecialty(specialty.trim());
        d.setDeptId(deptId);

        try {
            doctorDAO.insertDoctor(d);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to create doctor", e);
            throw e;
        }
    }

    /**
     * Updates an existing doctor.
     *
     * @param doctorId  doctor ID
     * @param name      doctor's full name
     * @param specialty doctor's specialty
     * @param deptId    department ID
     * @throws Exception if validation fails or database error occurs
     */
    public void updateDoctor(int doctorId, String name, String specialty, int deptId) throws Exception {
        if (doctorId <= 0) {
            throw new IllegalArgumentException("Invalid doctor ID");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor name is required");
        }
        if (specialty == null || specialty.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialty is required");
        }
        if (deptId <= 0) {
            throw new IllegalArgumentException("Valid department ID is required");
        }

        Doctor d = new Doctor();
        d.setDoctorId(doctorId);
        d.setName(name.trim());
        d.setSpecialty(specialty.trim());
        d.setDeptId(deptId);

        try {
            doctorDAO.updateDoctor(d);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to update doctor ID: " + doctorId, e);
            throw e;
        }
    }

    /**
     * Deletes a doctor by ID.
     *
     * @param id doctor ID
     * @throws Exception if database error occurs
     */
    public void deleteDoctor(int id) throws Exception {
        try {
            doctorDAO.deleteDoctor(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to delete doctor ID: " + id, e);
            throw e;
        }
    }
}