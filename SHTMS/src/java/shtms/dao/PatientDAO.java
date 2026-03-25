package shtms.dao;

import shtms.model.Patient;
import shtms.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    public List<Patient> getAllPatients() throws Exception {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM Patients ORDER BY patient_id";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapPatient(rs));
            }
        }
        return list;
    }

    public Patient getPatientById(int id) throws Exception {
        String sql = "SELECT * FROM Patients WHERE patient_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapPatient(rs);
                }
            }
        }
        return null;
    }

    public int insertPatient(Patient p) throws Exception {
        String sql = "INSERT INTO Patients (name, dob, gender) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getName());
            // Convert LocalDate to java.sql.Date
            ps.setDate(2, (p.getDob() != null) ? Date.valueOf(p.getDob()) : null);
            ps.setString(3, p.getGender());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public boolean updatePatient(Patient p) throws Exception {
        String sql = "UPDATE Patients SET name=?, dob=?, gender=? WHERE patient_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setDate(2, (p.getDob() != null) ? Date.valueOf(p.getDob()) : null);
            ps.setString(3, p.getGender());
            ps.setInt(4, p.getPatientId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deletePatient(int id) throws Exception {
        String sql = "DELETE FROM Patients WHERE patient_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Patient mapPatient(ResultSet rs) throws SQLException {
        Patient p = new Patient();
        p.setPatientId(rs.getInt("patient_id"));
        p.setName(rs.getString("name"));
        // Convert java.sql.Date to LocalDate
        Date sqlDate = rs.getDate("dob");
        if (sqlDate != null) {
            p.setDob(sqlDate.toLocalDate());
        }
        p.setGender(rs.getString("gender"));
        return p;
    }
}