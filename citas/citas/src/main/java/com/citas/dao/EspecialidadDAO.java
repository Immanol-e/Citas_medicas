package com.citas.dao;

import com.citas.db.ConexionBD;
import com.citas.modelo.Especialidad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EspecialidadDAO {
    public List<Especialidad> listar() throws Exception {
        List<Especialidad> lista = new ArrayList<Especialidad>();
        String sql = "SELECT id, nombre FROM especialidades ORDER BY nombre";
        Connection conn = ConexionBD.obtenerConexion();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            lista.add(new Especialidad(rs.getInt("id"), rs.getString("nombre")));
        }
        rs.close();
        st.close();
        conn.close();
        return lista;
    }

    public void insertar(String nombre) throws Exception {
        String sql = "INSERT INTO especialidades(nombre) VALUES (?)";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nombre.trim());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public Especialidad buscarPorNombre(String nombre) throws Exception {
        String sql = "SELECT id, nombre FROM especialidades WHERE nombre=?";
        Connection conn = ConexionBD.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nombre);
        ResultSet rs = ps.executeQuery();
        Especialidad especialidad = null;
        if (rs.next()) {
            especialidad = new Especialidad(rs.getInt("id"), rs.getString("nombre"));
        }
        rs.close();
        ps.close();
        conn.close();
        return especialidad;
    }

    public int contar() throws Exception {
        String sql = "SELECT COUNT(*) total FROM especialidades";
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
}
