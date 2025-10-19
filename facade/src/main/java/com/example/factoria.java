    package com.example;

    public class factoria {

        private static factoria instancia;

        private factoria() {

        }
        public static factoria getInstancia() {
            if (instancia == null) {
                instancia = new factoria();
            }
            return instancia;
        }
        public Iclase CraerClaseA(){
            return new ClaseA();
        }
        public Iclase CraerClaseB(String destino, String mensaje){
            return new ClaseB(destino,mensaje);
        }
        public Iclase CraerClaseC(String texto){
            return new ClaseC(texto);
        }
    }
