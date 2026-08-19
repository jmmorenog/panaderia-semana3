package co.edu.ucompensar.web2.panaderia.exception;

/**
 * Se lanza unicamente cuando un producto que SI requiere harina
 * (por ejemplo, Croissants) no tiene existencias en el inventario.
 *
 * Corrige BUG-404 (Diapositiva 11): "Error de validacion al comprar
 * articulos sin harina (Botella de Agua)". El sistema original lanzaba
 * esta excepcion para cualquier producto, incluso los que no necesitan
 * harina, deteniendo el flujo de compra.
 */
public class SinHarinaException extends RuntimeException {

    public SinHarinaException(String message) {
        super(message);
    }
}
