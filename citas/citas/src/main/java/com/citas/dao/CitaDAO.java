package com.citas.dao;

import com.citas.db.ConexionBD;
import com.citas.modelo.Cita;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {
    public int insertar(Cita cita) throws Exception {
        String sql = "INSERT INTO citas(paciente_id, doctor_id, fecha_cita, hora_cita, motivo, estado) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setInt(1, cita.getPacienteId());
        ps.setInt(2, cita.getDoctorId());
        ps.setDate(3, java.sql.Date.valueOf(cita.getFecha()));
        ps.setTime(4, java.sql.Time.valueOf(cita.getHora()));
        ps.setString(5, cita.getMotivo());
        ps.setString(6, cita.getEstado());
        ps.executeUpdate();

        int id = 0;
        ResultSet keys = ps.getGeneratedKeys();
        if (keys.next()) {
            id = keys.getInt(1);
        }
        keys.close();
        ps.close();
        conn.close();
        return id;
    }

    public List<Cita> listarTodas() throws Exception {
        String sql = consultaBase() + " ORDER BY c.fecha_cita DESC, c.hora_cita DESC";
        return listarPorSql(sql, -1);
    }

    public List<Cita> listarPorPaciente(int pacienteId) throws Exception {
        String sql = consultaBase() + " WHERE p.id=? ORDER BY c.fecha_cita DESC, c.hora_cita DESC";
        return listarPorSql(sql, pacienteId);
    }

    public Cita buscarPorId(int id) throws Exception {
        String sql = consultaBase() + " WHERE c.id=?";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Cita cita = null;
        if (rs.next()) {
            cita = mapear(rs);
        }
        rs.close();
        ps.close();
        conn.close();
        return cita;
    }

    public void cancelar(int id) throws Exception {
        String sql = "UPDATE citas SET estado='Cancelada' WHERE id=?";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public int contarHoy() throws Exception {
        String sql = "SELECT COUNT(*) total FROM citas WHERE fecha_cita=CURDATE()";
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

    public int contarTodas() throws Exception {
        String sql = "SELECT COUNT(*) total FROM citas";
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

    private List<Cita> listarPorSql(String sql, int pacienteId) throws Exception {
        List<Cita> lista = new ArrayList<Cita>();
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        if (pacienteId > 0) {
            ps.setInt(1, pacienteId);
        }
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(mapear(rs));
        }
        rs.close();
        ps.close();
        conn.close();
        return lista;
    }

    private String consultaBase() {
        return "SELECT c.id, c.paciente_id, c.doctor_id, p.nombre paciente, d.nombre doctor, "
                + "e.nombre especialidad, d.consultorio, c.fecha_cita, c.hora_cita, c.motivo, c.estado "
                + "FROM citas c "
                + "INNER JOIN pacientes p ON c.paciente_id=p.id "
                + "INNER JOIN doctores d ON c.doctor_id=d.id "
                + "INNER JOIN especialidades e ON d.especialidad_id=e.id";
    }

    private Cita mapear(ResultSet rs) throws Exception {
        Cita cita = new Cita();
        cita.setId(rs.getInt("id"));
        cita.setPacienteId(rs.getInt("paciente_id"));
        cita.setDoctorId(rs.getInt("doctor_id"));
        cita.setPaciente(rs.getString("paciente"));
        cita.setDoctor(rs.getString("doctor"));
        cita.setEspecialidad(rs.getString("especialidad"));
        cita.setConsultorio(rs.getString("consultorio"));
        cita.setFecha(rs.getDate("fecha_cita").toLocalDate());
        cita.setHora(rs.getTime("hora_cita").toLocalTime());
        cita.setMotivo(rs.getString("motivo"));
        cita.setEstado(rs.getString("estado"));
        return cita;
    }
}
