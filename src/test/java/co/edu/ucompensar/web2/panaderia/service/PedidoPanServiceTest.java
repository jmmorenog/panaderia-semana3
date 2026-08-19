package co.edu.ucompensar.web2.panaderia.service;

import co.edu.ucompensar.web2.panaderia.exception.CantidadInvalidaException;
import co.edu.ucompensar.web2.panaderia.exception.SinHarinaException;
import co.edu.ucompensar.web2.panaderia.model.Producto;
import co.edu.ucompensar.web2.panaderia.model.ResumenPedido;
import co.edu.ucompensar.web2.panaderia.repository.InventarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias de PedidoPanService siguiendo el flujo TDD
 * Red-Green-Refactor (Diapositiva 10) y el Nivel 1 de independencia
 * (Diapositiva 4: "El Panadero Solitario" / pruebas unitarias con mocks).
 *
 * Los colaboradores externos (InventarioRepository, NotificacionProveedorSMS)
 * se simulan con "Hornos de Juguete" (@Mock) para aislar por completo la
 * logica de PedidoPanService, el "Chef Principal" (@InjectMocks), de la base
 * de datos real y del proveedor SMS real (Diapositiva 8).
 */
@ExtendWith(MockitoExtension.class)
class PedidoPanServiceTest {

    @Mock
    InventarioRepository inventario; // El simulador del almacen

    @Mock
    NotificacionProveedorSMS sms; // El simulador de mensajes

    @InjectMocks
    PedidoPanService pedidoService; // El Chef (a quien probamos)

    private static final Producto CROISSANT =
            new Producto("Croissant", new BigDecimal("6000"), true);

    private static final Producto AGUA_MANANTIAL =
            new Producto("Agua Manantial", new BigDecimal("3000"), false);

    @Nested
    @DisplayName("Camino feliz: crear pedido valido")
    class CrearPedidoExitoso {

        @Test
        @DisplayName("GREEN: con harina disponible, calcula el total correctamente")
        void testCrearPedido_conHarinaDisponible_creaPedidoExitoso() {
            // Controlando el universo simulado
            when(inventario.hayHarina()).thenReturn(true);

            ResumenPedido resumen = pedidoService.crearPedido(CROISSANT, 3);

            assertEquals(3, resumen.getCantidad());
            assertEquals(new BigDecimal("18000"), resumen.getTotal());
            verify(sms, never()).enviarAlertaReabastecimiento(anyString());
        }
    }

    @Nested
    @DisplayName("Taller 'El Croissant Negativo' (Diapositiva 5)")
    class ValidacionDeCantidad {

        @Test
        @DisplayName("RED->GREEN: una cantidad negativa lanza CantidadInvalidaException")
        void testCrearPedido_cantidadNegativa_lanzaExcepcion() {
            assertThrows(CantidadInvalidaException.class,
                    () -> pedidoService.crearPedido(CROISSANT, -5));

            // Refactor: la validacion ocurre antes de tocar el inventario
            verify(inventario, never()).hayHarina();
        }

        @Test
        @DisplayName("RED->GREEN: una cantidad igual a cero tambien es invalida")
        void testCrearPedido_cantidadCero_lanzaExcepcion() {
            assertThrows(CantidadInvalidaException.class,
                    () -> pedidoService.crearPedido(CROISSANT, 0));
        }
    }

    @Nested
    @DisplayName("BUG-404: validacion de harina en articulos que no la requieren (Diapositiva 11)")
    class ValidacionDeHarina {

        @Test
        @DisplayName("GREEN (fix BUG-404): comprar agua no consulta ni exige harina")
        void testCrearPedido_productoSinHarina_noValidaInventarioDeHarina() {
            ResumenPedido resumen = pedidoService.crearPedido(AGUA_MANANTIAL, 2);

            assertEquals(new BigDecimal("6000"), resumen.getTotal());
            verify(inventario, never()).hayHarina();
        }

        @Test
        @DisplayName("GREEN: comprar croissant sin harina lanza SinHarinaException y notifica al proveedor")
        void testCrearPedido_croissantSinHarina_lanzaSinHarinaExceptionYNotifica() {
            when(inventario.hayHarina()).thenReturn(false);

            assertThrows(SinHarinaException.class,
                    () -> pedidoService.crearPedido(CROISSANT, 1));

            verify(sms).enviarAlertaReabastecimiento(anyString());
        }
    }
}
