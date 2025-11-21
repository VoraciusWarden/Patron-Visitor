package modelo;

import visitantes.Visitor;

public class Ropa extends Producto {

    public Ropa(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void aceptar(Visitor visitor) {
        visitor.visitar(this);
    }
}
