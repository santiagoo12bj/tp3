package TP3.MedioDePago;

class Criptomoneda implements MedioDePago {
    private String wallet;

    public Criptomoneda(String wallet) {
        this.wallet = wallet;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Verificando blockchain...");
        System.out.println("Transfiriendo $" + monto + " desde wallet " + wallet);
        return true;
    }

    @Override
    public String getNombre() {
        return "Criptomoneda";
    }
}