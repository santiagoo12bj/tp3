package TP3.MedioDePago;

public abstract class PagoBase {


    private final String titular;

    public PagoBase(String titular) {
        this.titular = titular;
    }

    public abstract boolean
    procesarPago(double monto);

    protected  boolean
        validarMonto (double monto){
    return monto > 0;
    }
}
