package com.example;

public class ProductClaseC implements Iproduct {
    
    public ProductClaseC() {
        System.out.println("Creando Producto de la Clase C");
    }

    @Override
    public String publicarInformacion() {
        return "Producto de la Clase C";
    }

}
