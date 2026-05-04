package TP3;

import java.util.ArrayList;
import java.util.List;

public class StreamingMain {
    public static  void main(String[] args){
        List<Streaming.Suscripcion> suscripciones = new ArrayList<>();
        suscripciones.add(new PlanBasicoStreaming("santiago@gmail.com", "C001", 3000));
        suscripciones.add(new Streaming.PlanFamiliarStreaming("fabianac@gmail.com", "C002", 3000, 4));
        suscripciones.add(new Streaming.PlanPremiunStreaming("mateoL@gmail.com", "C003", 3000));

        double gananciasTotales = 0;
        System.out.println("=== FACTURACION MENSUAL ===");

        for (Streaming.Suscripcion s : suscripciones) {
            double costo = s.calcularCostoMensual();
            System.out.println(s.getInfo() + " | Costo: $" + costo);
            gananciasTotales += costo;
        }
        System.out.println(" Ganaancias Totales: $" + gananciasTotales);
    }
}
