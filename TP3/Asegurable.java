package TP3;

public interface Asegurable {
    double calcularPrimaSeguro();
}
class FurgonetaAsegurable extends Furgoneta implements Asegurable {
    public FurgonetaAsegurable (String marca, String modelo, double tarifaBase, double capacidadCargaKg){
        super(marca, modelo, tarifaBase, capacidadCargaKg);
    }
    @Override
    public double calcularPrimaSeguro(){
        return tarifaBase * 0.05;
    }
}