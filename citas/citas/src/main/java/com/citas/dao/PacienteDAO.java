package com.citas.dao;

import com.citas.db.ConexionBD;
import com.citas.modelo.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {
    public int insertar(Paciente paciente) throws Exception {
        String sql = "INSERT INTO pacientes(nombre, edad, sexo, telefono, correo, direccion, sintoma_principal, observaciones, especialidad_sugerida) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, paciente.getNombre());
        if (paciente.getEdad() > 0) {
            ps.setInt(2, paciente.getEdad());
        } else {
            ps.setNull(2, Types.INTEGER);
        }
        ps.setString(3, paciente.getSexo());
        ps.setString(4, paciente.getTelefono());
        ps.setString(5, paciente.getCorreo());
        ps.setString(6, paciente.getDireccion());
        ps.setString(7, paciente.getSintomaPrincipal());
        ps.setString(8, paciente.getObservaciones());
        ps.setString(9, paciente.getEspecialidadSugerida());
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

    public void actualizarSintomas(int pacienteId, String sintoma, String observaciones, String especialidad) throws Exception {
        String sql = "UPDATE pacientes SET sintoma_principal=?, observaciones=?, especialidad_sugerida=? WHERE id=?";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, sintoma);
        ps.setString(2, observaciones);
        ps.setString(3, especialidad);
        ps.setInt(4, pacienteId);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Paciente> listar() throws Exception {
        List<Paciente> lista = new ArrayList<Paciente>();
        String sql = "SELECT * FROM pacientes ORDER BY id DESC";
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

    public Paciente buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM pacientes WHERE id=?";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Paciente paciente = null;
        if (rs.next()) {
            paciente = mapear(rs);
        }
        rs.close();
        ps.close();
        conn.close();
        return paciente;
    }

    public int contar() throws Exception {
        String sql = "SELECT COUNT(*) total FROM pacientes";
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

    private Paciente mapear(ResultSet rs) throws Exception {
        return new Paciente(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getInt("edad"),
                rs.getString("sexo"),
                rs.getString("telefono"),
                rs.getString("correo"),
                rs.getString("direccion"),
                rs.getString("sintoma_principal"),
                rs.getString("observaciones"),
                rs.getString("especialidad_sugerida")
        );
    }
}
