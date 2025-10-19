package com.example;

public class ClaseA implements Iclase {
    private double id;
    private String nombres;
    private String apellidos;

    public void cargarInformacionTerceros(){
        System.out.println("Cargando informacion de terceros...");
    }
    @Override
    public String obtenerInformacion() {
        return "ID: " + id + ", Nombres: " + nombres + ", Apellidos: " + apellidos;
    }
    public double getId() {
        return id;
    }
    public void setId(double id) {
        this.id = id;
    }
    public String getombres(){
        return nombres;
    }
    public void setNombres(String nombres){
        this.nombres = nombres;
    }
    public String getApellidos(){
        return apellidos;
    }
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
}
