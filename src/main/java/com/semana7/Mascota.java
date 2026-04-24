package com.semana7;

public class Mascota {

    private String tipo;
    private String nombre;
    private int edad;
    private boolean tieneVacunas;

    public Mascota(String tipo, String nombre, int edad, boolean tieneVacunas) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.edad = edad;
        this.tieneVacunas = tieneVacunas;
    }

    public Mascota(){}

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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

    public boolean isTieneVacunas() {
        return tieneVacunas;
    }

    public void setTieneVacunas(boolean tieneVacunas) {
        this.tieneVacunas = tieneVacunas;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "tipo='" + tipo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", tieneVacunas=" + tieneVacunas +
                '}';
    }
}
