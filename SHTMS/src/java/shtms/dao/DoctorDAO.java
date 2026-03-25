package shtms.dao;

import shtms.model.Doctor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import shtms.util.DatabaseUtil;

public class DoctorDAO {
    
    public List<Doctor> getAllDoctors() throws Exception {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT d.*, dept.dept_name FROM Doctors d " +
                     "LEFT JOIN Departments dept ON d.dept_id = dept.dept_id " +
                     "ORDER BY d.doctor_id";
      try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Doctor doc = new Doctor();
                doc.setDoctorId(rs.getInt("doctor_id"));
                doc.setName(rs.getString("name"));
                doc.setSpecialty(rs.getString("specialty"));
                doc.setDeptId(rs.getInt("dept_id"));
                doc.setDeptName(rs.getString("dept_name"));
                list.add(doc);
            }
        }
        return list;
    }
    
    public Doctor getDoctorById(int id) throws Exception {
        Doctor doc = null;
        String sql = "SELECT * FROM Doctors WHERE doctor_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    doc = new Doctor();
                    doc.setDoctorId(rs.getInt("doctor_id"));
                    doc.setName(rs.getString("name"));
                    doc.setSpecialty(rs.getString("specialty"));
                    doc.setDeptId(rs.getInt("dept_id"));
                }
            }
        }
        return doc;
    }
    
    public int insertDoctor(Doctor d) throws Exception {
        String sql = "INSERT INTO Doctors (name, specialty, dept_id) VALUES (?, ?, ?)";
       try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"doctor_id"})) {
            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialty());
            ps.setInt(3, d.getDeptId());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    
    public boolean updateDoctor(Doctor d) throws Exception {
        String sql = "UPDATE Doctors SET name=?, specialty=?, dept_id=? WHERE doctor_id=?";
    try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialty());
            ps.setInt(3, d.getDeptId());
            ps.setInt(4, d.getDoctorId());
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteDoctor(int id) throws Exception {
        String sql = "DELETE FROM Doctors WHERE doctor_id=?";
  try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}