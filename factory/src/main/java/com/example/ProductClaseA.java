package com.example;

public class ProductClaseA implements Iproduct {
    
    public ProductClaseA() {
        System.out.println("Creando Producto de la Clase A");
    }

    @Override
    public String publicarInformacion() {
        return "Producto de la Clase A";
    }
    
}
