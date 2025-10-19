package com.example;

public class Main {
    public static void main(String[] args) {
        factoria fabrica = factoria.getInstancia();
        ImplemantacionFachada fachada = new ImplemantacionFachada(fabrica);
        fachada.enviarMensaje(1, "Santiago", "Cardona", "s@gmail.com", "Juan","Hola mundo");
        System.out.println(fachada.informacionEnviadaSubsistemas());
        fabrica.CraerClaseA();
    }
}