package TP3;

public class Streaming {
    abstract class Suscripcion{
        protected String email;
        protected String numeroCliente;
        protected double costoBase;

        public  Suscripcion(String email, String numeroCliente, double costoBase){
            this.email = email;
            this.numeroCliente = numeroCliente;
            this.costoBase = costoBase;
        }
        public abstract double calcularCostoMensual();
        public String getInfo(){
            return  "Cliente" + numeroCliente + " | Email: " + email;
        }
    }

    static class PlanPremiunStreaming extends Suscripcion {
        private static final double CARGO_4K_OFFLINE = 2000;

        public PlanPremiunStreaming(String email, String numeroCliente, double costoBase){
            super(email, numeroCliente, costoBase);
        }
        @Override
        public double calcularCostoMensual(){
            return costoBase + CARGO_4K_OFFLINE;
        }
    }

    public static class PlanFamiliarStreaming extends Suscripcion {
        private int cantidadPerfiles;
        private static final double RECARGO_POR_PERFIL = 500;

        public PlanFamiliarStreaming(String email, String numeroCliente, double costoBase, int cantidadPerfiles){
            super(email, numeroCliente, costoBase);
            this.cantidadPerfiles = cantidadPerfiles;
        }
        @Override
        public double calcularCostoMensual() {
            int perfilesExtra = cantidadPerfiles -1;
            if (perfilesExtra < 0)= perfilesExtra = 0;
            return costoBase + (perfilesExtra * RECARGO_POR_PERFIL);
        }
    }
}
