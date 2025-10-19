package com.example;

public class ClaseB implements Iclase {
    private String destino;
    private String remitente;
    private String mensaje;

    public ClaseB(String destino, String mensaje) {
        this.destino = destino;
        this.mensaje = mensaje;
    }

    @Override
    public String obtenerInformacion() {
        return "Destino: " + destino + ", Remitente: " + remitente +", Mensaje: " + mensaje;
    }
    public void enviarMensaje(){
        System.out.println("Enviando mensaje a " + destino +" Remitente "+remitente +": " + mensaje);
    }
    public void setRemitente(String remitente){
        this.remitente = remitente;
    };
}
