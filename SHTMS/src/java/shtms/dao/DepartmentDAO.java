package shtms.dao;

import shtms.model.Department;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import shtms.util.DatabaseUtil;

public class DepartmentDAO {
    
    public List<Department> getAllDepartments() throws Exception {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT * FROM Departments ORDER BY dept_id";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Department d = new Department();
                d.setDeptId(rs.getInt("dept_id"));
                d.setDeptName(rs.getString("dept_name"));
                d.setLocation(rs.getString("location"));
                list.add(d);
            }
        }
        return list;
    }
    
    public Department getDepartmentById(int id) throws Exception {
        Department d = null;
        String sql = "SELECT * FROM Departments WHERE dept_id=?";
       try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    d = new Department();
                    d.setDeptId(rs.getInt("dept_id"));
                    d.setDeptName(rs.getString("dept_name"));
                    d.setLocation(rs.getString("location"));
                }
            }
        }
        return d;
    }
    
    public int insertDepartment(Department d) throws Exception {
        String sql = "INSERT INTO Departments (dept_name, location) VALUES (?, ?)";
    try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"dept_id"})) {
            ps.setString(1, d.getDeptName());
            ps.setString(2, d.getLocation());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    
    public boolean updateDepartment(Department d) throws Exception {
        String sql = "UPDATE Departments SET dept_name=?, location=? WHERE dept_id=?";
      try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getDeptName());
            ps.setString(2, d.getLocation());
            ps.setInt(3, d.getDeptId());
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteDepartment(int id) throws Exception {
        String sql = "DELETE FROM Departments WHERE dept_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}