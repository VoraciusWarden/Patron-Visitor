package modelo;

import visitantes.Visitor;

public class Libro extends Producto {

    public Libro(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void aceptar(Visitor visitor) {
        visitor.visitar(this);
    }
}
