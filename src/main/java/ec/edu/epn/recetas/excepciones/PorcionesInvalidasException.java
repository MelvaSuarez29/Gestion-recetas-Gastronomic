package ec.edu.epn.recetas.excepciones;

public class PorcionesInvalidasException extends RuntimeException {
    public PorcionesInvalidasException(String mensaje) {
        super(mensaje);
    }

}
