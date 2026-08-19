package co.edu.ucompensar.web2.panaderia.model;

import java.math.BigDecimal;

/**
 * Representa la "Pantalla de Cobro" (componente critico identificado en el
 * Taller "El Croissant Negativo", Diapositiva 5): el resultado que ve el
 * cliente luego de procesar un pedido, ya validado y con el total calculado.
 */
public class ResumenPedido {

    private final Producto producto;
    private final int cantidad;
    private final BigDecimal total;

    public ResumenPedido(Producto producto, int cantidad, BigDecimal total) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = total;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "ResumenPedido{producto=%s, cantidad=%d, total=%s}"
                .formatted(producto.getNombre(), cantidad, total);
    }
}
