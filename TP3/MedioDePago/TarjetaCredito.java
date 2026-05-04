package TP3.MedioDePago;

class TarjetaCredito extends PagoBase {
    private String numero;
    private String cvv;
    
    public TarjetaCredito(String titular, String numero, String cvv){
        super (titular);
        this.numero = numero;
        this.cvv = cvv;
    }
    @Override
    public boolean
    procesarPago(double monto){
        if (!validarMonto(monto))
            return false;
        System.out.println("Conectando con banco...");
        String titular = "";
        System.out.println("Validando tarjeta" + numero + "de" + titular);
        System.out.println("Cobrando $"+ monto + " con tarjeta");
        return true;
    }

    public boolean validarMonto(double monto) {
        return false;
    }

    @Override public String getNombre(){
        return "Tarjeta De Credito";
    } 
}
