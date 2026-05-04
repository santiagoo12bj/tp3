class PaypPal implements MedioDePago {
    private String email;
    public PaypPal(String email) {
        this.email = email;
    }
}

@Override
public boolean
procesarPago(double monto) {
    System.out.println("Redirigiendo a paypal...");
    String email;
    System.out.println("Usuario: "+ email + "autorizo pago de $" + monto);
    return true;
}
@Override
public String getNombre(){
    return "Paypal";
}

void main() {
}
