package TP3;

 class Furgoneta extends Vehiculo {
    private double capacidadCargaKg;

    public Furgoneta(String marca, String modelo, double tarifaBase, double capacidadCargaKg){
        super(marca, modelo, tarifaBase);
        this.capacidadCargaKg = capacidadCargaKg;
    }
    @Override
     public void mostrarDetalle(){
        System.out.println("FURGONETA - Marca: " + marca + ", Modelo" + modelo);
        System.out.println("Tarifa base: $" + tarifaBase + ", Carga" + capacidadCargaKg + "kg");
    }
}
