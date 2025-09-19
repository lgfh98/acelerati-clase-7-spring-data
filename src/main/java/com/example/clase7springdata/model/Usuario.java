package com.example.clase7springdata.model;

public class Usuario {
    private String nombre;
    private String correo;
    private int edad;
    private String ocupacion;

    public Usuario() { }

    public Usuario(String nombre, String correo, int edad, String ocupacion) {
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
        this.ocupacion = ocupacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }
}
