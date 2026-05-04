package TP3;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class FlotaTransporte {
    public static void main(String[] args){
        List<Vehiculo> flota = new ArrayList<>();
        flota.add(new Furgoneta("Mercedes", "Sprinter", 15000, 1200));
        flota.add(new Motocicleta("Honda", "Cg 150", 5000, 150));
        flota.add(new FurgonetaAsegurable("Iveco", "Daily", 18000, 1500));
        System.out.println("==== REPORTE DE FLOTA====");
        for (Vehiculo v : flota){
            v.mostrarDetalle();
            System.out.println("Costo 3 dias: $" + v.calcularCostoAlquiler(3));
            System.out.println("-------------");
        }
    }
}
