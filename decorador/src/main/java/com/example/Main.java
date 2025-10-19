package com.example;

public class Main {
    public static void main(String[] args) {
        Icomun claseInicial = new ClaseA();                                                                     
        System.out.println("claseInicial:"+claseInicial);
        claseInicial.codificar();

        Icomun claseA1 = new ClaseA();
        claseA1 = new ClaseB(new ClaseC(new ClaseD(claseA1)));
        System.out.println("claseA1:"+claseA1);
        claseA1.codificar();

        System.out.println("------------------");

        claseInicial = claseA1;
        System.out.println("claseInicial:"+claseInicial);
        claseInicial.codificar();

        System.out.println("------------------");

        Icomun claseA2 = new ClaseA();
        claseA2 = new ClaseD(new ClaseC(new ClaseB(claseA2)));
        claseA2.codificar();

       
        }
}