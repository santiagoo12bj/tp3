package TP3;


    abstract class Vehiculo {
        protected String marca;
        protected String modelo;
        protected double tarifaBase;

        public Vehiculo(String marca, String modelo, Double tarifaBase){
            this.marca = marca;
            this.modelo = modelo;
            this.tarifaBase = tarifaBase;
    }
    public abstract void mostrarDetalle();
    public double calcularCostoAlquiler(int dias){
        return tarifaBase * dias;
    }
    }


