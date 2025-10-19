package com.example;

public class ConcretFactory {
    private static ConcretFactory instancia;

    private ConcretFactory() {

    }
    public static ConcretFactory getInstancia(){
        if(instancia == null){
            instancia = new ConcretFactory();
        }
        return instancia;
    }


    public Iproduct crearProducto(String nombreClase){

        switch (nombreClase) {
            case "ProductClaseA":
                return new ProductClaseA();
            case "ProductClaseB":
                return new ProductClaseB();
            case "ProductClaseC":
                return new ProductClaseC();
            default:
                return (new ProductClaseA());
        }
    }
}
