package shtms.dao;

import shtms.model.Medication;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import shtms.util.DatabaseUtil;

public class MedicationDAO {
    
    public List<Medication> getAllMedications() throws Exception {
        List<Medication> list = new ArrayList<>();
        String sql = "SELECT * FROM medication_inventory";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Medication m = new Medication();
                m.setMedId(rs.getInt("med_id"));
                m.setMedName(rs.getString("med_name"));
                m.setStockLevel(rs.getInt("stock_level"));
                m.setUnit(rs.getString("unit"));
                m.setReorderLevel(rs.getInt("reorder_level"));
                list.add(m);
            }
        }
        return list;
    }
    
    public Medication getMedicationById(int id) throws Exception {
        Medication m = null;
        String sql = "SELECT * FROM medication_inventory WHERE med_id=?";
      try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    m = new Medication();
                    m.setMedId(rs.getInt("med_id"));
                    m.setMedName(rs.getString("med_name"));
                    m.setStockLevel(rs.getInt("stock_level"));
                    m.setUnit(rs.getString("unit"));
                    m.setReorderLevel(rs.getInt("reorder_level"));
                }
            }
        }
        return m;
    }
    
    public int insertMedication(Medication m) throws Exception {
        String sql = "INSERT INTO medication_inventory (med_name, stock_level, unit, reorder_level) VALUES (?,?,?,?)";
    try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getMedName());
            ps.setInt(2, m.getStockLevel());
            ps.setString(3, m.getUnit());
            ps.setInt(4, m.getReorderLevel());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    
    public boolean updateMedication(Medication m) throws Exception {
        String sql = "UPDATE medication_inventory SET med_name=?, stock_level=?, unit=?, reorder_level=? WHERE med_id=?";
 try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getMedName());
            ps.setInt(2, m.getStockLevel());
            ps.setString(3, m.getUnit());
            ps.setInt(4, m.getReorderLevel());
            ps.setInt(5, m.getMedId());
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteMedication(int id) throws Exception {
        String sql = "DELETE FROM medication_inventory WHERE med_id=?";
    try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}