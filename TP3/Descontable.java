package TP3;

interface Descontable {
    double aplicarDescuento (double porcentaje);
}
class PlanPremiumConDescuento extends Streaming.PlanPremiunStreaming implements Descontable{
    public PlanPremiumConDescuento(String email, String numeroCliente, double costoBase){
        super(email, numeroCliente, costoBase);
    }
    @Override
    public double aplicarDescuento(double porcentaje) {
        double costo = calcularCostoMensual();
        return costo - (costo * porcentaje / 100);
    }
}