package com.example;

public class ClaseB extends AbstractDecorator {
    public ClaseB(Icomun componente) {
        super(componente);
    }

    @Override
    public void codificar() {
        super.codificar();
        System.out.println("Codificacion Clase B");
    }
    
}
