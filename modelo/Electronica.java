package modelo;

import visitantes.Visitor;

public class Electronica extends Producto {

    public Electronica(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void aceptar(Visitor visitor) {
        visitor.visitar(this);
    }
}
