package shtms.dao;

import shtms.model.Prescription;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import shtms.util.DatabaseUtil;

public class PrescriptionDAO {
    
    public List<Prescription> getAllPrescriptions() throws Exception {
        List<Prescription> list = new ArrayList<>();
        String sql = "SELECT p.*, pt.name as patient_name, d.name as doctor_name " +
                     "FROM Prescriptions p " +
                     "JOIN Patients pt ON p.patient_id = pt.patient_id " +
                     "JOIN Doctors d ON p.doctor_id = d.doctor_id " +
                     "ORDER BY p.prescription_id";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Prescription pr = new Prescription();
                pr.setPrescriptionId(rs.getInt("prescription_id"));
                pr.setPatientId(rs.getInt("patient_id"));
                pr.setDoctorId(rs.getInt("doctor_id"));
                pr.setMedication(rs.getString("medication"));
                pr.setDosage(rs.getString("dosage"));
                pr.setPatientName(rs.getString("patient_name"));
                pr.setDoctorName(rs.getString("doctor_name"));
                list.add(pr);
            }
        }
        return list;
    }
    
    public Prescription getPrescriptionById(int id) throws Exception {
        Prescription pr = null;
        String sql = "SELECT * FROM Prescriptions WHERE prescription_id=?";
try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    pr = new Prescription();
                    pr.setPrescriptionId(rs.getInt("prescription_id"));
                    pr.setPatientId(rs.getInt("patient_id"));
                    pr.setDoctorId(rs.getInt("doctor_id"));
                    pr.setMedication(rs.getString("medication"));
                    pr.setDosage(rs.getString("dosage"));
                }
            }
        }
        return pr;
    }
    
    public int insertPrescription(Prescription pr) throws Exception {
        String sql = "INSERT INTO Prescriptions (patient_id, doctor_id, medication, dosage) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"prescription_id"})) {
            ps.setInt(1, pr.getPatientId());
            ps.setInt(2, pr.getDoctorId());
            ps.setString(3, pr.getMedication());
            ps.setString(4, pr.getDosage());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    
    public boolean updatePrescription(Prescription pr) throws Exception {
        String sql = "UPDATE Prescriptions SET patient_id=?, doctor_id=?, medication=?, dosage=? WHERE prescription_id=?";
      try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pr.getPatientId());
            ps.setInt(2, pr.getDoctorId());
            ps.setString(3, pr.getMedication());
            ps.setString(4, pr.getDosage());
            ps.setInt(5, pr.getPrescriptionId());
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deletePrescription(int id) throws Exception {
        String sql = "DELETE FROM Prescriptions WHERE prescription_id=?";
  try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}