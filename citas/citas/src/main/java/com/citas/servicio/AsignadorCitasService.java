package com.citas.servicio;

import com.citas.dao.CitaDAO;
import com.citas.dao.DoctorDAO;
import com.citas.dao.EspecialidadDAO;
import com.citas.dao.PacienteDAO;
import com.citas.modelo.Cita;
import com.citas.modelo.Doctor;
import com.citas.modelo.Especialidad;
import com.citas.modelo.Paciente;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

public class AsignadorCitasService {
    private final EspecialidadDAO especialidadDAO = new EspecialidadDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    private final CitaDAO citaDAO = new CitaDAO();

    private final List<LocalTime> horarios = Arrays.asList(
            LocalTime.of(9, 0),
            LocalTime.of(10, 30),
            LocalTime.of(12, 0),
            LocalTime.of(15, 0),
            LocalTime.of(16, 30)
    );

    public String sugerirEspecialidad(String sintoma) {
        String texto = limpiar(sintoma);

        if (contiene(texto, "pecho", "corazon", "palpitacion", "presion", "cardio")) {
            return "Cardiología";
        }
        if (contiene(texto, "cabeza", "migra", "mareo", "convulsion", "neurolog", "desmayo")) {
            return "Neurología";
        }
        if (contiene(texto, "piel", "roncha", "comezon", "acne", "mancha", "dermat")) {
            return "Dermatología";
        }
        if (contiene(texto, "hueso", "golpe", "fractura", "rodilla", "brazo", "pierna", "espalda", "trauma")) {
            return "Traumatología";
        }
        if (contiene(texto, "estomago", "vomito", "diarrea", "gastr", "abdomen", "colon")) {
            return "Gastroenterología";
        }
        if (contiene(texto, "oido", "nariz", "garganta", "amigdala", "otorrino")) {
            return "Otorrinolaringología";
        }
        if (contiene(texto, "nino", "niña", "bebe", "pediatr")) {
            return "Pediatría";
        }
        return "Medicina General";
    }

    public Cita programarCitaAutomatica(int pacienteId, String sintoma, String observaciones,
                                        LocalDate fechaSolicitada, LocalTime horaSolicitada) throws Exception {
        Paciente paciente = pacienteDAO.buscarPorId(pacienteId);
        if (paciente == null) {
            throw new Exception("No se encontró el paciente seleccionado.");
        }

        String especialidadNombre = sugerirEspecialidad(sintoma);
        Especialidad especialidad = especialidadDAO.buscarPorNombre(especialidadNombre);
        if (especialidad == null) {
            especialidadDAO.insertar(especialidadNombre);
            especialidad = especialidadDAO.buscarPorNombre(especialidadNombre);
        }

        List<Doctor> doctores = doctorDAO.listarDisponiblesPorEspecialidad(especialidad.getId());
        if (doctores.isEmpty()) {
            throw new Exception("No hay doctores disponibles para la especialidad: " + especialidadNombre);
        }

        LocalDate fecha = fechaSolicitada == null ? LocalDate.now().plusDays(1) : fechaSolicitada;
        LocalTime hora = buscarHorarioDisponible(doctores, fecha, horaSolicitada);
        Doctor doctor = buscarDoctorLibre(doctores, fecha, hora);

        if (doctor == null) {
            throw new Exception("No hay horarios disponibles para esa fecha. Intenta con otra fecha.");
        }

        pacienteDAO.actualizarSintomas(pacienteId, sintoma, observaciones, especialidadNombre);

        Cita cita = new Cita();
        cita.setPacienteId(pacienteId);
        cita.setDoctorId(doctor.getId());
        cita.setFecha(fecha);
        cita.setHora(hora);
        cita.setMotivo(sintoma);
        cita.setEstado("Confirmada");

        int id = citaDAO.insertar(cita);
        return citaDAO.buscarPorId(id);
    }

    private LocalTime buscarHorarioDisponible(List<Doctor> doctores, LocalDate fecha, LocalTime horaSolicitada) throws Exception {
        if (horaSolicitada != null) {
            Doctor doctor = buscarDoctorLibre(doctores, fecha, horaSolicitada);
            if (doctor != null) {
                return horaSolicitada;
            }
        }

        for (LocalTime horario : horarios) {
            Doctor doctor = buscarDoctorLibre(doctores, fecha, horario);
            if (doctor != null) {
                return horario;
            }
        }
        return horaSolicitada == null ? horarios.get(0) : horaSolicitada;
    }

    private Doctor buscarDoctorLibre(List<Doctor> doctores, LocalDate fecha, LocalTime hora) throws Exception {
        for (Doctor doctor : doctores) {
            if (doctorDAO.estaLibre(doctor.getId(), fecha, hora)) {
                return doctor;
            }
        }
        return null;
    }

    private boolean contiene(String texto, String... claves) {
        for (String clave : claves) {
            if (texto.contains(clave)) {
                return true;
            }
        }
        return false;
    }

    private String limpiar(String texto) {
        if (texto == null) {
            return "";
        }
        String normal = Normalizer.normalize(texto.toLowerCase(), Normalizer.Form.NFD);
        return normal.replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
    }
}
