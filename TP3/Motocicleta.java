package TP3;
class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta(String marca, String modelo, double tarifaBase, int cilindrada){
        super(marca, modelo, tarifaBase);
        this.cilindrada = cilindrada;
    }
    @Override
    public void mostrarDetalle(){
        System.out.println("MOTOCICLETA - Marca" + marca + ", Modelo: " + modelo);
        System.out.println("Tarifa base: $" + tarifaBase + ", Cilindrada" + cilindrada + "cc");
    }
}

