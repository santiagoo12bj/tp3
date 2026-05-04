package TP3.MedioDePago;
import java.util.ArrayList;
import java.util.List;

interface MedioDePago {
    boolean procesarPago (double monto);
    String getNombre();
}
