package com.example;

public interface IFacade {
    public void enviarMensaje(double id,String nombres,String apellidos,String email_destino,String remitente,String texto_mensaje);

    public String informacionEnviadaSubsistemas();
}