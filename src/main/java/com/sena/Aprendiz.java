package com.sena;

public class Aprendiz {

    private String correo;
    private String documento;
    private int edad;
    private String nombre;

    public Aprendiz(String correo, String documento, int edad, String nombre) {
        setCorreo(correo);
        this.documento = documento;
        setEdad(edad);
        this.nombre = nombre;
    }

    public String getCorreo() { return correo; }
    public String getDocumento() { return documento; }
    public int getEdad() { return edad; }
    public String getNombre() { return nombre; }

    public void setCorreo(String correo) {
        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException("Correo inválido. Debe contener '@'.");
        }
        this.correo = correo;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String presentarse() {
        return "Aprendiz{" +
                "correo='" + correo + '\'' +
                ", documento='" + documento + '\'' +
                ", edad=" + edad +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}