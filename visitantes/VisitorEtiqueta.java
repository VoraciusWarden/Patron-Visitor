package visitantes;

import modelo.*;

public class VisitorEtiqueta implements Visitor {

    @Override
    public void visitar(Libro libro) {
        System.out.println("[ETIQUETA]");
        System.out.println("Producto: " + libro.getNombre());
        System.out.println("Categoría: Libro");
        System.out.println("Precio: $" + libro.getPrecio());
        System.out.println();
    }

    @Override
    public void visitar(Ropa ropa) {
        System.out.println("[ETIQUETA]");
        System.out.println("Producto: " + ropa.getNombre());
        System.out.println("Categoría: Ropa");
        System.out.println("Precio: $" + ropa.getPrecio());
        System.out.println();
    }

    @Override
    public void visitar(Electronica electronica) {
        System.out.println("[ETIQUETA]");
        System.out.println("Producto: " + electronica.getNombre());
        System.out.println("Categoría: Electrónica");
        System.out.println("Precio: $" + electronica.getPrecio());
        System.out.println();
    }
}
