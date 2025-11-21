package visitantes;

import modelo.Libro;
import modelo.Ropa;
import modelo.Electronica;

public interface Visitor {
    void visitar(Libro libro);
    void visitar(Ropa ropa);
    void visitar(Electronica electronica);
}
