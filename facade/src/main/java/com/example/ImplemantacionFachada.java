package com.example;

public class ImplemantacionFachada implements IFacade {
    private ClaseA claseA;
    private ClaseB claseB;
    private ClaseC claseC;

    private final factoria fabrica;

    public ImplemantacionFachada(factoria fabrica) {
        this.fabrica = fabrica;
    }
    @Override
    public void enviarMensaje(double id,String nombres, String apellidos,
            String email_destino,String remitente ,String texto_mensaje) {
                factoria fabrica = factoria.getInstancia();
                claseA = (ClaseA) fabrica.CraerClaseA();
                claseA.setId(id);
                claseA.setNombres(nombres); 
                claseA.setApellidos(apellidos);
                claseA.cargarInformacionTerceros();

                claseB = (ClaseB) fabrica.CraerClaseB(email_destino, texto_mensaje);
                claseB.enviarMensaje();
                claseB.setRemitente(remitente);

                claseC = (ClaseC) fabrica.CraerClaseC(texto_mensaje);
    }
    @Override
    public String informacionEnviadaSubsistemas() {
        return "Informacion enviada desde los subsistemas: \n" +
               "ClaseA - ID: " + claseA.getId() + ", Nombres: " + claseA.getombres() + ", Apellidos: " + claseA.getApellidos()
               + "\nClaseB - " + claseB.obtenerInformacion()
                + "\nClaseC - Texto: " + claseC.getTexto();
            }

}
