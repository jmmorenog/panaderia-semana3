package co.edu.ucompensar.web2.panaderia.exception;

/**
 * Se lanza cuando el carrito recibe una cantidad menor o igual a cero.
 *
 * Corrige el defecto mostrado en el Taller "El Croissant Negativo"
 * (Diapositiva 5): el carrito permitia ingresar cantidades negativas
 * (Cantidad: -5, Total a pagar: $-15.000) porque el programador original
 * solo probo con numeros positivos (sesgo del panadero, Diapositiva 3).
 */
public class CantidadInvalidaException extends RuntimeException {

    public CantidadInvalidaException(String message) {
        super(message);
    }
}
