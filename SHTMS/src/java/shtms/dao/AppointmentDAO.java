package shtms.dao;

import shtms.model.Appointment;
import shtms.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    public List<Appointment> getAllAppointments() throws Exception {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT a.*, p.name as patient_name, d.name as doctor_name " +
                     "FROM Appointments a " +
                     "JOIN Patients p ON a.patient_id = p.patient_id " +
                     "JOIN Doctors d ON a.doctor_id = d.doctor_id " +
                     "ORDER BY a.appointment_date DESC";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Appointment a = mapAppointment(rs);
                a.setPatientName(rs.getString("patient_name"));
                a.setDoctorName(rs.getString("doctor_name"));
                list.add(a);
            }
        }
        return list;
    }

    public Appointment getAppointmentById(int id) throws Exception {
        String sql = "SELECT * FROM Appointments WHERE appointment_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapAppointment(rs);
                }
            }
        }
        return null;
    }

    public int insertAppointment(Appointment a) throws Exception {
        String sql = "INSERT INTO Appointments (patient_id, doctor_id, appointment_date, reason) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setDate(3, Date.valueOf(a.getAppointmentDate())); // LocalDate → java.sql.Date
            ps.setString(4, a.getReason());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public boolean updateAppointment(Appointment a) throws Exception {
        String sql = "UPDATE Appointments SET patient_id=?, doctor_id=?, appointment_date=?, reason=? WHERE appointment_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setDate(3, Date.valueOf(a.getAppointmentDate()));
            ps.setString(4, a.getReason());
            ps.setInt(5, a.getAppointmentId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteAppointment(int id) throws Exception {
        String sql = "DELETE FROM Appointments WHERE appointment_id=?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Appointment mapAppointment(ResultSet rs) throws SQLException {
        Appointment a = new Appointment();
        a.setAppointmentId(rs.getInt("appointment_id"));
        a.setPatientId(rs.getInt("patient_id"));
        a.setDoctorId(rs.getInt("doctor_id"));
        a.setAppointmentDate(rs.getDate("appointment_date").toLocalDate()); // Convert to LocalDate
        a.setReason(rs.getString("reason"));
        return a;
    }
}