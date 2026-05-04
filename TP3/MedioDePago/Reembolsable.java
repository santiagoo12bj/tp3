package TP3.MedioDePago;

interface Reembolsable {
    boolean reembolsar(double monto);
}

interface Auditable {
    void registrarAuditoria(String operacion);
}

class TarjetaCreditoCompleta extends TarjetaCredito implements Reembolsable, Auditable {
    public TarjetaCreditoCompleta(String titular, String numero, String cvv) {
        super(titular, numero, cvv);
    }

    @Override
    public boolean reembolsar(double monto) {
        System.out.println("Reembolsando $" + monto + " a tarjeta");
        return true;
    }

    @Override
    public void registrarAuditoria(String operacion) {
        System.out.println("AUDIT: " + operacion + " por " + titular);
    }
}
