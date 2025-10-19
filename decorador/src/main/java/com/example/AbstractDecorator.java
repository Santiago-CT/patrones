package com.example;

public abstract class AbstractDecorator implements Icomun{
    protected Icomun componente;

    public AbstractDecorator(Icomun componente) {
        this.componente = componente;
    }

    @Override
    public void codificar() {
        componente.codificar();
    }
    
}
