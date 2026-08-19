package co.edu.ucompensar.web2.panaderia.repository;

import org.springframework.stereotype.Repository;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Implementacion de referencia en memoria de InventarioRepository.
 *
 * En un proyecto real esta clase consultaria la base de datos de stock.
 * Para efectos academicos, mantiene una bandera simple que puede
 * ajustarse con {@link #setHarinaDisponible(boolean)}. Las pruebas
 * unitarias de PedidoPanService NO usan esta clase: usan un
 * {@code @Mock InventarioRepository} (Nivel 1 de independencia,
 * Diapositiva 4) para permanecer aisladas de este componente.
 */
@Repository
public class InventarioRepositoryImpl implements InventarioRepository {

    private final AtomicBoolean harinaDisponible = new AtomicBoolean(true);

    @Override
    public boolean hayHarina() {
        return harinaDisponible.get();
    }

    public void setHarinaDisponible(boolean disponible) {
        harinaDisponible.set(disponible);
    }
}
