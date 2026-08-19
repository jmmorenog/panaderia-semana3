package co.edu.ucompensar.web2.panaderia.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Producto del catalogo de la panaderia virtual.
 *
 * El atributo {@code requiereHarina} es la clave para corregir el BUG-404
 * (Diapositiva 11): no todos los productos del carrito son productos
 * horneados. Un "Agua Manantial", por ejemplo, no requiere harina y por lo
 * tanto no debe disparar una SinHarinaException al comprarlo.
 */
public class Producto {

    private final String nombre;
    private final BigDecimal precio;
    private final boolean requiereHarina;

    public Producto(String nombre, BigDecimal precio, boolean requiereHarina) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        if (precio == null || precio.signum() < 0) {
            throw new IllegalArgumentException("El precio del producto no puede ser negativo.");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.requiereHarina = requiereHarina;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public boolean isRequiereHarina() {
        return requiereHarina;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto producto)) return false;
        return requiereHarina == producto.requiereHarina
                && Objects.equals(nombre, producto.nombre)
                && Objects.equals(precio, producto.precio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, precio, requiereHarina);
    }

    @Override
    public String toString() {
        return "Producto{nombre='%s', precio=%s, requiereHarina=%s}"
                .formatted(nombre, precio, requiereHarina);
    }
}
