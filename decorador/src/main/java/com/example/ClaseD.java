package com.example;

public class ClaseD extends AbstractDecorator{
    public ClaseD(Icomun componente){
        super(componente);
    }
    @Override
    public void codificar(){
        super.codificar();
        System.out.println("Codificacion Clase D");
}}
