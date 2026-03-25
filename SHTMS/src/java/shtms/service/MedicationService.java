
package shtms.service;

import shtms.dao.MedicationDAO;
import shtms.model.Medication;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MedicationService {
    private static final Logger LOGGER = Logger.getLogger(MedicationService.class.getName());
    private final MedicationDAO medicationDAO = new MedicationDAO();

    public List<Medication> getAllMedications() throws Exception {
        try {
            return medicationDAO.getAllMedications();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve all medications", e);
            throw e;
        }
    }

    public Medication getMedicationById(int id) throws Exception {
        try {
            return medicationDAO.getMedicationById(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to retrieve medication ID: " + id, e);
            throw e;
        }
    }

    public void createMedication(String medName, int stockLevel, String unit, int reorderLevel) throws Exception {
        if (medName == null || medName.trim().isEmpty()) throw new IllegalArgumentException("Medication name is required");
        if (stockLevel < 0) throw new IllegalArgumentException("Stock level cannot be negative");
        if (reorderLevel < 0) throw new IllegalArgumentException("Reorder level cannot be negative");

        Medication m = new Medication();
        m.setMedName(medName.trim());
        m.setStockLevel(stockLevel);
        m.setUnit(unit != null ? unit.trim() : null);
        m.setReorderLevel(reorderLevel);

        try {
            medicationDAO.insertMedication(m);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to create medication", e);
            throw e;
        }
    }

    public void updateMedication(int medId, String medName, int stockLevel, String unit, int reorderLevel) throws Exception {
        if (medId <= 0) throw new IllegalArgumentException("Invalid medication ID");
        if (medName == null || medName.trim().isEmpty()) throw new IllegalArgumentException("Medication name is required");
        if (stockLevel < 0) throw new IllegalArgumentException("Stock level cannot be negative");
        if (reorderLevel < 0) throw new IllegalArgumentException("Reorder level cannot be negative");

        Medication m = new Medication();
        m.setMedId(medId);
        m.setMedName(medName.trim());
        m.setStockLevel(stockLevel);
        m.setUnit(unit != null ? unit.trim() : null);
        m.setReorderLevel(reorderLevel);

        try {
            medicationDAO.updateMedication(m);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to update medication ID: " + medId, e);
            throw e;
        }
    }

    public void deleteMedication(int id) throws Exception {
        try {
            medicationDAO.deleteMedication(id);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to delete medication ID: " + id, e);
            throw e;
        }
    }
}