package com.example;

public class ProductClaseB implements Iproduct {
    
    public ProductClaseB() {
    System.out.println("Creando Producto de la Clase B");
    }
    @Override
    public String publicarInformacion() {
        return "Producto de la Clase B";
    }
    
}
