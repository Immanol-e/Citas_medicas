CREATE DATABASE IF NOT EXISTS citas
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE citas;

CREATE TABLE IF NOT EXISTS especialidades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pacientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    edad INT,
    sexo VARCHAR(20),
    telefono VARCHAR(30),
    correo VARCHAR(120),
    direccion VARCHAR(255),
    sintoma_principal VARCHAR(255),
    observaciones TEXT,
    especialidad_sugerida VARCHAR(100),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS doctores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    especialidad_id INT NOT NULL,
    telefono VARCHAR(30),
    consultorio VARCHAR(30),
    disponible BOOLEAN NOT NULL DEFAULT TRUE,
    UNIQUE KEY uk_doctor_nombre (nombre),
    CONSTRAINT fk_doctor_especialidad
        FOREIGN KEY (especialidad_id)
        REFERENCES especialidades(id)
        ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS citas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    paciente_id INT NOT NULL,
    doctor_id INT NOT NULL,
    fecha_cita DATE NOT NULL,
    hora_cita TIME NOT NULL,
    motivo VARCHAR(255) NOT NULL,
    estado VARCHAR(50) NOT NULL DEFAULT 'Confirmada',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_cita_paciente
        FOREIGN KEY (paciente_id)
        REFERENCES pacientes(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_cita_doctor
        FOREIGN KEY (doctor_id)
        REFERENCES doctores(id)
        ON DELETE CASCADE,
    UNIQUE KEY uk_doctor_fecha_hora (doctor_id, fecha_cita, hora_cita)
) ENGINE=InnoDB;

INSERT IGNORE INTO especialidades(nombre) VALUES
('Medicina General'),
('Cardiología'),
('Neurología'),
('Dermatología'),
('Traumatología'),
('Gastroenterología'),
('Pediatría'),
('Otorrinolaringología');

INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible)
SELECT 'Dra. Ana Pérez', id, '809-111-2222', '201', TRUE FROM especialidades WHERE nombre='Neurología';

INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible)
SELECT 'Dr. Luis Ramírez', id, '809-222-3333', '202', TRUE FROM especialidades WHERE nombre='Cardiología';

INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible)
SELECT 'Dra. Sofía Morales', id, '809-333-4444', '203', TRUE FROM especialidades WHERE nombre='Dermatología';

INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible)
SELECT 'Dr. Carlos Mejía', id, '809-444-5555', '204', TRUE FROM especialidades WHERE nombre='Traumatología';

INSERT IGNORE INTO doctores(nombre, especialidad_id, telefono, consultorio, disponible)
SELECT 'Dra. Laura Gómez', id, '809-555-6666', '205', TRUE FROM especialidades WHERE nombre='Medicina General';
