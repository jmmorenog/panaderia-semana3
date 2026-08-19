package co.edu.ucompensar.web2.panaderia.service;

/**
 * "El simulador de mensajes" (Diapositiva 9).
 *
 * Representa el envio de un SMS real al proveedor de harina cuando el
 * inventario se agota. Se simula con Mockito en las pruebas para no
 * depender de un proveedor SMS real, lento, fragil y costoso
 * (Diapositiva 8: "El Horno de Juguete").
 */
public interface NotificacionProveedorSMS {

    /**
     * Notifica al proveedor externo que se debe reabastecer harina.
     *
     * @param mensaje contenido de la notificacion
     */
    void enviarAlertaReabastecimiento(String mensaje);
}
