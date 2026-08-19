package co.edu.ucompensar.web2.panaderia.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Implementacion de referencia de NotificacionProveedorSMS.
 *
 * En produccion esta clase invocaria una pasarela SMS real (lenta, fragil y
 * costosa, Diapositiva 8: "El Horno de Juguete"). Aqui solo deja registro
 * en el log. Las pruebas unitarias de PedidoPanService usan
 * {@code @Mock NotificacionProveedorSMS} en su lugar, para que ninguna
 * prueba dependa de un proveedor externo real.
 */
@Service
public class NotificacionProveedorSMSImpl implements NotificacionProveedorSMS {

    private static final Logger log = LoggerFactory.getLogger(NotificacionProveedorSMSImpl.class);

    @Override
    public void enviarAlertaReabastecimiento(String mensaje) {
        log.warn("[SMS proveedor] {}", mensaje);
    }
}
