package com.example;

public class ClaseC implements Iclase {
    private String texto;

    public ClaseC(String texto) {
        this.texto = texto;
    }
    @Override
    public String obtenerInformacion() {
        return "Texto: " + texto;
    }
    public void procesarInformacion(){
        System.out.println("Procesando la siguiente informacion: " + texto.toUpperCase() );

    }

    public String getTexto() {
        return texto;
    }
}
