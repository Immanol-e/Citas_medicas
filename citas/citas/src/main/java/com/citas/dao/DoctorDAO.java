package com.citas.dao;

import com.citas.db.ConexionBD;
import com.citas.modelo.Doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    public void insertar(Doctor doctor) throws Exception {
        String sql = "INSERT INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible) VALUES (?, ?, ?, ?, ?)";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, doctor.getNombre());
        ps.setInt(2, doctor.getEspecialidadId());
        ps.setString(3, doctor.getTelefono());
        ps.setString(4, doctor.getConsultorio());
        ps.setBoolean(5, doctor.isDisponible());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Doctor> listar() throws Exception {
        List<Doctor> lista = new ArrayList<Doctor>();
        String sql = "SELECT d.id, d.nombre, d.especialidad_id, e.nombre especialidad, d.telefono, d.consultorio, d.disponible "
                + "FROM doctores d INNER JOIN especialidades e ON d.especialidad_id=e.id ORDER BY d.nombre";
        Connection conn = ConexionBD.obtenerConexion();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            lista.add(mapear(rs));
        }
        rs.close();
        st.close();
        conn.close();
        return lista;
    }

    public List<Doctor> listarDisponiblesPorEspecialidad(int especialidadId) throws Exception {
        List<Doctor> lista = new ArrayList<Doctor>();
        String sql = "SELECT d.id, d.nombre, d.especialidad_id, e.nombre especialidad, d.telefono, d.consultorio, d.disponible "
                + "FROM doctores d INNER JOIN especialidades e ON d.especialidad_id=e.id "
                + "WHERE d.especialidad_id=? AND d.disponible=TRUE ORDER BY d.nombre";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, especialidadId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(mapear(rs));
        }
        rs.close();
        ps.close();
        conn.close();
        return lista;
    }

    public int contar() throws Exception {
        String sql = "SELECT COUNT(*) total FROM doctores";
        Connection conn = ConexionBD.obtenerConexion();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        int total = 0;
        if (rs.next()) {
            total = rs.getInt("total");
        }
        rs.close();
        st.close();
        conn.close();
        return total;
    }

    public boolean estaLibre(int doctorId, LocalDate fecha, LocalTime hora) throws Exception {
        String sql = "SELECT COUNT(*) total FROM citas WHERE doctor_id=? AND fecha_cita=? AND hora_cita=?";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, doctorId);
        ps.setDate(2, java.sql.Date.valueOf(fecha));
        ps.setTime(3, java.sql.Time.valueOf(hora));
        ResultSet rs = ps.executeQuery();
        boolean libre = true;
        if (rs.next()) {
            libre = rs.getInt("total") == 0;
        }
        rs.close();
        ps.close();
        conn.close();
        return libre;
    }

    private Doctor mapear(ResultSet rs) throws Exception {
        return new Doctor(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getInt("especialidad_id"),
                rs.getString("especialidad"),
                rs.getString("telefono"),
                rs.getString("consultorio"),
                rs.getBoolean("disponible")
        );
    }
}
