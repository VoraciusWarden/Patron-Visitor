package app;

import modelo.*;
import visitantes.*;

public class Main {
    public static void main(String[] args) {

        Producto p1 = new Libro("El principito", 50000);
        Producto p2 = new Ropa("Chaqueta de cuero", 300000);
        Producto p3 = new Electronica("Audífonos Bluetooth", 150000);

        Visitor visitanteDescuento = new VisitorDescuento();
        Visitor visitanteEtiqueta = new VisitorEtiqueta();

        System.out.println("=== VISITOR DESCUENTO ===");
        p1.aceptar(visitanteDescuento);
        p2.aceptar(visitanteDescuento);
        p3.aceptar(visitanteDescuento);

        System.out.println("=== VISITOR ETIQUETA ===");
        p1.aceptar(visitanteEtiqueta);
        p2.aceptar(visitanteEtiqueta);
        p3.aceptar(visitanteEtiqueta);
    }
}
