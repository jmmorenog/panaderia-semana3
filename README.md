# Panaderia Virtual — Calidad en la Panaderia Virtual

Proyecto Spring Boot para el Momento Evaluativo 1 de **Pruebas de Software II
- Semana 3**: pruebas independientes, configuracion del proyecto y TDD con
JUnit 5 y Mockito, sobre la base `co.edu.ucompensar.web2.panaderia`.

## Stack

- Java 21
- Spring Boot 3.3.4 (Maven)
- JUnit 5 (`spring-boot-starter-test`)
- Mockito (`mockito-core`)

## Como ejecutar las pruebas

```bash
mvn test
```

## Estructura del proyecto

```
src/main/java/co/edu/ucompensar/web2/panaderia/
├── PanaderiaApplication.java
├── model/
│   ├── Producto.java          # nombre, precio, requiereHarina
│   └── ResumenPedido.java     # "Pantalla de Cobro"
├── repository/
│   ├── InventarioRepository.java       # interfaz ("el simulador del almacen")
│   └── InventarioRepositoryImpl.java   # implementacion en memoria
├── service/
│   ├── NotificacionProveedorSMS.java       # interfaz ("el simulador de mensajes")
│   ├── NotificacionProveedorSMSImpl.java   # implementacion de referencia (logs)
│   └── PedidoPanService.java               # "El Chef Principal" — logica de negocio
└── exception/
    ├── CantidadInvalidaException.java
    └── SinHarinaException.java

src/test/java/co/edu/ucompensar/web2/panaderia/service/
└── PedidoPanServiceTest.java   # @ExtendWith(MockitoExtension.class), @Mock, @InjectMocks
```

## Defectos corregidos (Taller "El Croissant Negativo" y BUG-404)

### 1. Cantidad negativa en el carrito

El carrito original permitia `Cantidad: -5` y calculaba
`Total a pagar: $-15.000`, porque el programador original solo probo con
numeros positivos (sesgo del panadero). `PedidoPanService.crearPedido`
ahora valida `cantidad <= 0` **antes** de tocar el inventario y lanza
`CantidadInvalidaException`.

### 2. BUG-404 — validacion de harina en productos que no la requieren

Reporte original:

| Campo | Valor |
|---|---|
| ID | BUG-404 |
| Severidad | Media |
| Titulo | Error de validacion al comprar articulos sin harina (Botella de Agua) |
| Pasos | 1) Agregar "Agua Manantial" al carrito. 2) Hacer clic en "Pagar". |
| Esperado | Compra procesada con exito |
| Actual | El sistema arroja `SinHarinaException` y detiene el flujo |

`Producto` ahora declara `requiereHarina`. `PedidoPanService` solo consulta
`InventarioRepository.hayHarina()` cuando el producto lo requiere, por lo
que productos como "Agua Manantial" se compran sin pasar por esa
validacion.

## Flujo TDD aplicado (Red → Green → Refactor)

Cada caso de `PedidoPanServiceTest` sigue el ciclo de la Diapositiva 10:

1. **Red**: se escribe la prueba primero (p. ej. `testCrearPedido_cantidadNegativa_lanzaExcepcion`)
   con el resultado esperado; falla porque la validacion aun no existe.
2. **Green**: se agrega el minimo de codigo en `PedidoPanService` para que
   la prueba pase (el `if (cantidad <= 0) throw ...`).
3. **Refactor**: se limpia el orden de las validaciones (la cantidad se
   valida antes de tocar `InventarioRepository`, verificado con
   `verify(inventario, never()).hayHarina()`), sin alterar el
   comportamiento observable.

## Matriz de independencia — Componente critico: Pantalla de Cobro

Analisis pedido en la Diapositiva 5 ("Misión por Equipos"), usando los
4 Niveles de Independencia de la Diapositiva 4:

| Nivel Elegido | Justificación | Ventaja Concreta | Riesgo/Costo |
|---|---|---|---|
| Nivel 1 — El Panadero Solitario (mismo programador) | Se usa durante el desarrollo diario de `PedidoPanService`, ya que el ciclo TDD Red-Green-Refactor exige feedback inmediato en cada commit. | Verificación inmediata: `mvn test` corre en segundos con JUnit 5 + Mockito, sin depender de base de datos ni SMS real. | Sesgo total: el mismo autor que escribió el bug de la cantidad negativa pudo no contemplar el caso BUG-404; no sustituye una revisión externa. |
| Nivel 2 — El Ayudante de Cocina (compañero de equipo) | Antes de fusionar la rama `dev/nombre-apellido`, un compañero revisa el Pull Request y ejecuta las pruebas localmente. | Rompe el sesgo del autor original; detecta casos límite no cubiertos (p. ej. cantidad = 0). | Comparte el mismo contexto y supuestos del equipo; puede pasar por alto errores de dominio que todo el equipo asume como correctos. |
| Nivel 3 — El Inspector Interno (QA separado) | **Recomendado para la Pantalla de Cobro**, por ser un componente crítico que maneja dinero: un equipo de QA separado valida el flujo de pago de punta a punta antes de producción. | Mayor objetividad y perspectiva de negocio: valida no solo que el código compile, sino que el total cobrado sea correcto para el cliente real. | Cuello de botella: depende de la disponibilidad del equipo de QA y puede introducir fricción/retrasos frente al ritmo de desarrollo. |
| Nivel 4 — El Crítico Gastronómico (consultor externo) | Se reservaría para una auditoría de seguridad de pagos antes de un lanzamiento mayor, no para cada iteración semanal. | Objetividad absoluta, sin vínculo con el diseño original del carrito. | Alto costo financiero y curva de aprendizaje pronunciada; poco práctico para el ritmo semanal del curso. |

**Conclusión**: para la Pantalla de Cobro (componente crítico que calcula
`Total a pagar`), el curso opera principalmente en **Nivel 1** durante el
desarrollo TDD, pero el flujo de entrega exige pasar por **Nivel 2**
(revisión de compañero antes del merge a `dev/nombre-apellido`) y, dado que
maneja dinero, se recomienda escalar a **Nivel 3** antes de integrarse al
repositorio base, tal como advierte la nota de la Diapositiva 4: *"la
pasarela de pagos exige más independencia que el color del botón"*.

## Flujo de trabajo Git

```bash
git init
git checkout -b dev/nombre-apellido
git add .
git commit -m "Configuracion inicial + TDD PedidoPanService (JUnit 5 + Mockito)"
```

> Recordatorio Final (Diapositiva 12): todo el código evaluable debe
> integrarse en la rama `dev/nombre-apellido` del repositorio base antes
> del Momento Evaluativo 1 (20%).
