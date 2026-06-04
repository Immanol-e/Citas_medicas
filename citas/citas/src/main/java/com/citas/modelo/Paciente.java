package com.citas.modelo;

public class Paciente {
    private int id;
    private String nombre;
    private int edad;
    private String sexo;
    private String telefono;
    private String correo;
    private String direccion;
    private String sintomaPrincipal;
    private String observaciones;
    private String especialidadSugerida;

    public Paciente() {
    }

    public Paciente(int id, String nombre, int edad, String sexo, String telefono, String correo,
                    String direccion, String sintomaPrincipal, String observaciones, String especialidadSugerida) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.sintomaPrincipal = sintomaPrincipal;
        this.observaciones = observaciones;
        this.especialidadSugerida = especialidadSugerida;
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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getSintomaPrincipal() {
        return sintomaPrincipal;
    }

    public void setSintomaPrincipal(String sintomaPrincipal) {
        this.sintomaPrincipal = sintomaPrincipal;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEspecialidadSugerida() {
        return especialidadSugerida;
    }

    public void setEspecialidadSugerida(String especialidadSugerida) {
        this.especialidadSugerida = especialidadSugerida;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
