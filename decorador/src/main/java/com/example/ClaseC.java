package com.example;

public class ClaseC extends AbstractDecorator {
    public ClaseC(Icomun componente) {
        super(componente);
    }
    @Override
    public void codificar() {
        super.codificar();
        System.out.println("Codificacion Clase C");
    }
}
