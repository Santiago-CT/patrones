package com.example;

public class Main {
    public static void main(String[] args) {
        ConcretFactory fabrica = ConcretFactory.getInstancia();
        Iproduct interfazProducto;
        interfazProducto = fabrica.crearProducto("ProductClaseA");
        System.out.println(interfazProducto.publicarInformacion());
        interfazProducto = fabrica.crearProducto("ProductClaseB");
        System.out.println(interfazProducto.publicarInformacion());
        interfazProducto = fabrica.crearProducto("ProductClaseC");
        System.out.println(interfazProducto.publicarInformacion());

    }
}