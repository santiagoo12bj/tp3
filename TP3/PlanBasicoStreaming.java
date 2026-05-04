package TP3;

class PlanBasicoStreaming extends Streaming.Suscripcion {
    public PlanBasicoStreaming(String email, String numeroCliente, double costoBase){
        super(email, numeroCliente, costoBase);
    }
    @Override
    public double calcularCostoMensual(){
        return costoBase;
    }
}
