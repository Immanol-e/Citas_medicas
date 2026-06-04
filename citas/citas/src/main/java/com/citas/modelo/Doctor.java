package com.citas.modelo;

public class Doctor {
    private int id;
    private String nombre;
    private int especialidadId;
    private String especialidad;
    private String telefono;
    private String consultorio;
    private boolean disponible;

    public Doctor() {
    }

    public Doctor(int id, String nombre, int especialidadId, String especialidad,
                  String telefono, String consultorio, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.especialidadId = especialidadId;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.consultorio = consultorio;
        this.disponible = disponible;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEspecialidadId() {
        return especialidadId;
    }

    public void setEspecialidadId(int especialidadId) {
        this.especialidadId = especialidadId;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return nombre + " - " + especialidad;
    }
}
