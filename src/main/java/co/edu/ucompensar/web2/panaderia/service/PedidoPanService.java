package co.edu.ucompensar.web2.panaderia.service;

import co.edu.ucompensar.web2.panaderia.exception.CantidadInvalidaException;
import co.edu.ucompensar.web2.panaderia.exception.SinHarinaException;
import co.edu.ucompensar.web2.panaderia.model.Producto;
import co.edu.ucompensar.web2.panaderia.model.ResumenPedido;
import co.edu.ucompensar.web2.panaderia.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * "El Chef Principal" (Diapositiva 9): la clase bajo prueba de este
 * ejercicio. Contiene la logica de negocio para crear un pedido en la
 * panaderia virtual, ya con los dos defectos de la Semana 3 corregidos:
 *
 * <ol>
 *     <li><b>Croissant Negativo</b> (Diapositiva 5): rechaza cantidades
 *     menores o iguales a cero antes de calcular cualquier total.</li>
 *     <li><b>BUG-404</b> (Diapositiva 11): solo valida existencia de harina
 *     para productos que realmente la requieren (Producto#requiereHarina).
 *     Un producto como "Agua Manantial" se compra sin pasar por el
 *     inventario de harina.</li>
 * </ol>
 */
@Service
public class PedidoPanService {

    private final InventarioRepository inventario;
    private final NotificacionProveedorSMS sms;

    @Autowired
    public PedidoPanService(InventarioRepository inventario, NotificacionProveedorSMS sms) {
        this.inventario = inventario;
        this.sms = sms;
    }

    public ResumenPedido crearPedido(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }

        // --- Fix Diapositiva 5: "El Croissant Negativo" ---
        // El carrito original permitia Cantidad: -5 y Total: $-15.000.
        // Toda cantidad debe ser estrictamente positiva.
        if (cantidad <= 0) {
            throw new CantidadInvalidaException(
                    "La cantidad debe ser mayor que cero. Valor recibido: " + cantidad);
        }

        // --- Fix BUG-404: solo se valida harina si el producto la requiere ---
        if (producto.isRequiereHarina() && !inventario.hayHarina()) {
            sms.enviarAlertaReabastecimiento(
                    "Sin harina disponible para preparar: " + producto.getNombre());
            throw new SinHarinaException(
                    "No hay harina suficiente para preparar " + producto.getNombre());
        }

        BigDecimal total = producto.getPrecio().multiply(BigDecimal.valueOf(cantidad));
        return new ResumenPedido(producto, cantidad, total);
    }
}
