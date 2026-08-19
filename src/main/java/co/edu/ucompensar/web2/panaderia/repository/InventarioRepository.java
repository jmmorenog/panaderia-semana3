package co.edu.ucompensar.web2.panaderia.repository;

/**
 * "El simulador del almacen" (Diapositiva 9).
 *
 * En produccion esta interfaz se implementaria contra la base de datos real
 * del inventario. En las pruebas unitarias se simula con Mockito
 * (@Mock InventarioRepository inventario) para que PedidoPanService pueda
 * probarse en total aislamiento (Nivel 1 de independencia, Diapositiva 4).
 */
public interface InventarioRepository {

    /**
     * Indica si actualmente hay harina disponible para preparar productos
     * horneados (croissants, pan, etc.).
     */
    boolean hayHarina();
}
