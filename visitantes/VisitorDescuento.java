package visitantes;

import modelo.*;

public class VisitorDescuento implements Visitor {

    @Override
    public void visitar(Libro libro) {
        double precioFinal = libro.getPrecio() * 0.90; // 10% descuento
        System.out.println("Libro: " + libro.getNombre());
        System.out.println("Precio original: $" + libro.getPrecio());
        System.out.println("Precio con descuento (10%): $" + precioFinal);
        System.out.println();
    }

    @Override
    public void visitar(Ropa ropa) {
        double precioFinal = ropa.getPrecio() * 0.80; // 20% descuento
        System.out.println("Ropa: " + ropa.getNombre());
        System.out.println("Precio original: $" + ropa.getPrecio());
        System.out.println("Precio con descuento (20%): $" + precioFinal);
        System.out.println();
    }

    @Override
    public void visitar(Electronica electronica) {
        double precioFinal = electronica.getPrecio() * 0.85; // 15% descuento
        System.out.println("Electrónica: " + electronica.getNombre());
        System.out.println("Precio original: $" + electronica.getPrecio());
        System.out.println("Precio con descuento (15%): $" + precioFinal);
        System.out.println();
    }
}
