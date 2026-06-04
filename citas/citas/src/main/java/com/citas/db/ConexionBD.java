package com.citas.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    private static final String HOST = "localhost";
    private static final String PUERTO = "3306";
    private static final String BASE_DATOS = "citas";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    private static final String URL_SERVIDOR = "jdbc:mysql://" + HOST + ":" + PUERTO
            + "/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String URL_BASE = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DATOS
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver de MySQL. Revisa Maven.", e);
        }
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL_BASE, USUARIO, CONTRASENA);
    }

    public static void inicializarBD() throws SQLException {
        crearBaseDatos();
        crearTablas();
        insertarDatosIniciales();
    }

    private static void crearBaseDatos() throws SQLException {
        Connection conn = DriverManager.getConnection(URL_SERVIDOR, USUARIO, CONTRASENA);
        Statement st = conn.createStatement();
        st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + BASE_DATOS
                + " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        st.close();
        conn.close();
    }

    private static void crearTablas() throws SQLException {
        Connection conn = obtenerConexion();
        Statement st = conn.createStatement();

        st.executeUpdate("CREATE TABLE IF NOT EXISTS especialidades ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "nombre VARCHAR(100) NOT NULL UNIQUE"
                + ") ENGINE=InnoDB");

        st.executeUpdate("CREATE TABLE IF NOT EXISTS pacientes ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "nombre VARCHAR(120) NOT NULL,"
                + "edad INT,"
                + "sexo VARCHAR(20),"
                + "telefono VARCHAR(30),"
                + "correo VARCHAR(120),"
                + "direccion VARCHAR(255),"
                + "sintoma_principal VARCHAR(255),"
                + "observaciones TEXT,"
                + "especialidad_sugerida VARCHAR(100),"
                + "fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                + ") ENGINE=InnoDB");

        st.executeUpdate("CREATE TABLE IF NOT EXISTS doctores ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "nombre VARCHAR(120) NOT NULL,"
                + "especialidad_id INT NOT NULL,"
                + "telefono VARCHAR(30),"
                + "consultorio VARCHAR(30),"
                + "disponible BOOLEAN NOT NULL DEFAULT TRUE,"
                + "UNIQUE KEY uk_doctor_nombre (nombre),"
                + "CONSTRAINT fk_doctor_especialidad FOREIGN KEY (especialidad_id) "
                + "REFERENCES especialidades(id) ON DELETE RESTRICT"
                + ") ENGINE=InnoDB");

        st.executeUpdate("CREATE TABLE IF NOT EXISTS citas ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "paciente_id INT NOT NULL,"
                + "doctor_id INT NOT NULL,"
                + "fecha_cita DATE NOT NULL,"
                + "hora_cita TIME NOT NULL,"
                + "motivo VARCHAR(255) NOT NULL,"
                + "estado VARCHAR(50) NOT NULL DEFAULT 'Confirmada',"
                + "fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
                + "CONSTRAINT fk_cita_paciente FOREIGN KEY (paciente_id) REFERENCES pacientes(id) ON DELETE CASCADE,"
                + "CONSTRAINT fk_cita_doctor FOREIGN KEY (doctor_id) REFERENCES doctores(id) ON DELETE CASCADE,"
                + "UNIQUE KEY uk_doctor_fecha_hora (doctor_id, fecha_cita, hora_cita)"
                + ") ENGINE=InnoDB");

        st.close();
        conn.close();
    }

    private static void insertarDatosIniciales() throws SQLException {
        Connection conn = obtenerConexion();
        Statement st = conn.createStatement();

        st.executeUpdate("INSERT IGNORE INTO especialidades(nombre) VALUES "
                + "('Medicina General'),('Cardiología'),('Neurología'),('Dermatología'),"
                + "('Traumatología'),('Gastroenterología'),('Pediatría'),('Otorrinolaringología')");

        st.executeUpdate("INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible) "
                + "SELECT 'Dra. Ana Pérez', id, '809-111-2222', '201', TRUE FROM especialidades WHERE nombre='Neurología'");
        st.executeUpdate("INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible) "
                + "SELECT 'Dr. Luis Ramírez', id, '809-222-3333', '202', TRUE FROM especialidades WHERE nombre='Cardiología'");
        st.executeUpdate("INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible) "
                + "SELECT 'Dra. Sofía Morales', id, '809-333-4444', '203', TRUE FROM especialidades WHERE nombre='Dermatología'");
        st.executeUpdate("INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible) "
                + "SELECT 'Dr. Carlos Mejía', id, '809-444-5555', '204', TRUE FROM especialidades WHERE nombre='Traumatología'");
        st.executeUpdate("INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible) "
                + "SELECT 'Dra. Laura Gómez', id, '809-555-6666', '205', TRUE FROM especialidades WHERE nombre='Medicina General'");

        st.close();
        conn.close();
    }
}
