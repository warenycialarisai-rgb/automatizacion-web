# Automatización Web – Shady Meadows B&B

Proyecto de automatización de pruebas end-to-end sobre la aplicación **Shady Meadows B&B**, desarrollado en **Java** sobre la plantilla de **Lippia framework**, con **Cucumber/Gherkin**, **Selenium**, **TestNG** y el patrón **Page Object Model**. Los escenarios están escritos en español y cubren el recorrido completo de una reserva: desde que el visitante elige fechas hasta que el administrador la ve (y la elimina) en su panel.

## Qué tipo de pruebas son

Este proyecto contiene **pruebas automatizadas de interfaz de usuario (UI)**.
Selenium maneja un navegador real (Chrome) y hace lo mismo que haría una persona:
escribe fechas, hace clic, completa formularios y lee lo que aparece en pantalla.

## Qué se automatizó y por qué

Una aplicación de reservas tiene dos actores y un flujo que los une:

- **Visitante**: busca disponibilidad, elige habitación y reserva.
- **Administrador**: inicia sesión y controla la ocupación desde el panel.
- **El vínculo**: una reserva hecha por el visitante tiene que aparecer, con los datos correctos, en el panel del administrador.

Por eso los casos no prueban pantallas aisladas: cada feature representa una **historia de usuario** y el caso principal valida el recorrido completo entre ambos actores.

| Feature | Actor | Qué valida |
|---|---|---|
| `login.feature` | Administrador | Que se pueda acceder al panel de gestión |
| `reservation.feature` | Visitante → Administrador | Que una reserva se cree bien y quede registrada |
| `rooms.feature` | Administrador | Que pueda ver y eliminar reservas por habitación |

---

## Casos de prueba

### 1. Login de administrador

**Archivo:** `login.feature` · **Tags:** `@regression @admin @shadymeadows @login @smoke`

**Historia:** *Como administrador, quiero iniciar sesión en el panel, para gestionar las reservas del alojamiento.*

**Flujo:**
1. Ingresa a la página principal.
2. Hace clic en **Admin**.
3. Ingresa usuario y contraseña.
4. Hace clic en **Login**.
5. Es redirigido al panel de Rooms.

**Qué representa:** es la puerta de entrada a toda la parte administrativa. Si este escenario falla, los demás que dependen del panel también van a fallar, por eso está marcado como `@smoke`.

**Decisión propia:** las credenciales no están escritas en el `.feature`; el paso dice "ingresa username y password" y los valores se leen de las propiedades (`PropertyManager`). Así el escenario es legible y los datos sensibles no quedan expuestos en el Gherkin.

---

### 2. Crear una reserva exitosa (flujo E2E)

**Archivo:** `reservation.feature` · **Tags:** `@smoke @e2e @HU4 @reservaExitosa`

**Historia (HU4):** *Como visitante, quiero reservar una habitación completando mis datos, para asegurar mi estadía.*

**Flujo:**
1. Ingresa Check-in `24/12/2026` y Check-out `25/12/2026`.
2. Hace clic en **Check Availability** y llega a la sección *Our Rooms*.
3. Hace clic en **Book Now** sobre la habitación **Single**.
4. Verifica que se muestra la página de esa habitación.
5. Hace clic en **Reserve Now**, completa Firstname, Lastname, Email y Phone.
6. Vuelve a hacer clic en **Reserve Now**.
7. Verifica el mensaje **Booking Confirmed**.
8. Verifica que las fechas confirmadas coinciden con las ingresadas.
9. Entra al panel de administración y comprueba que la reserva quedó registrada.

**Qué representa:** es el escenario más importante del proyecto: el camino feliz completo, de punta a punta. No se conforma con ver el cartel de confirmación; **va al panel de administración a comprobar que el dato realmente se guardó**.

**Decisiones propias:**
- **Doble verificación de fechas:** la pantalla de confirmación muestra las fechas en formato `yyyy-MM-dd` y el usuario las ingresa como `dd/MM/yyyy`. Se escribió `formatearFecha()` para convertirlas y comparar el rango completo (`2026-12-24 - 2026-12-25`).
- **Verificación cruzada con el panel:** se guardan nombre, apellido y fechas ingresados y se busca una fila que coincida con *los cuatro datos a la vez*. Así no se confunde con reservas de otras ejecuciones.
- **Limpieza automática:** al terminar la verificación se elimina la reserva creada

---

### 3. Verificar que la reserva aparece en el panel Rooms

**Archivo:** `rooms.feature` · **Tags:** `@admin @rooms @regression @shadymeadows @verificarReserva`

**Historia:** *Como administrador, quiero ver y eliminar las reservas de cada habitación, para mantener el control de la ocupación.*

**Flujo:**
1. *(Precondición)* Se realiza una reserva con check-in `26/12/2026` y check-out `27/12/2026`.
2. El administrador inicia sesión.
3. Entra a la habitación **Single**.
4. Visualiza los datos de la reserva.

**Qué representa:** el lado del administrador. A diferencia del escenario 2, acá la reserva **no es el objetivo de la prueba, es la precondición**: se crea con un solo paso reutilizable y la prueba se concentra en lo que ve el admin.

**Decisiones propias:**
- Se creó el paso compuesto `se realizo una reserva con checkin ... y checkout ...` que encapsula todo el flujo de reserva con datos fijos (`test_roomsAdmin`, `test_Admin`). Esto evita repetir 10 pasos en cada escenario y mantiene el `.feature` corto y legible.
- Cada escenario usa **fechas distintas** para que nunca choquen entre sí aunque se ejecuten seguidos o en paralelo.

## Por qué el E2E no termina en "Booking Confirmed"

Una pantalla de *Booking Confirmed* solo demuestra que **la interfaz mostró un
mensaje**. No garantiza que la reserva exista en el sistema: el mensaje podría
aparecer aunque el dato no se haya guardado.

Por eso el flujo principal (`@e2e`) cruza dos partes de la aplicación:

1. **Lado del huésped:** busca disponibilidad, elige habitación, completa sus
   datos, reserva y verifica el mensaje y las fechas confirmadas.
2. **Lado del administrador:** inicia sesión en el panel y comprueba que la reserva
   aparece en la habitación correcta, con el mismo nombre, apellido y fechas.
3. **Limpieza:** elimina la reserva creada, para poder ejecutar el test las
   veces que haga falta sin dejar datos sucios.

 Si el mensaje de confirmación aparece pero la reserva no está en el panel, la prueba falla.

---

### 4. Eliminar una reserva

**Archivo:** `rooms.feature` · **Tags:** `@deleteReservation`

**Flujo:**
1. *(Precondición)* Se realiza una reserva con check-in `27/12/2026` y check-out `28/12/2026`.
2. El administrador inicia sesión.
3. Entra a la habitación **Single**.
4. Elimina la reserva del cliente.

**Qué representa:** la baja de una reserva, la operación inversa a la del escenario 2. Cierra el ciclo de vida completo: **crear → ver → eliminar**.

**Decisión propia:** este escenario usa `eliminarReserva()` (que **falla si no encuentra** la reserva), mientras que los de verificación usan `limpiarReserva()` (que **no falla** si no hay nada que borrar). Son dos comportamientos distintos a propósito: acá eliminar *es* la prueba, en los otros es solo ordenar.

---

## Decisiones de diseño

Estas son las decisiones que fui tomando durante el armado y la razón de cada una.

### Locators dinámicos con `%s`
En lugar de escribir un locator por cada habitación o botón, se usan XPath parametrizados:

```java
public static final String BUTTON_BOOK_NOW =
  "xpath://*[@id='rooms']//div[contains(@class,'room-card')][.//*[normalize-space()='%s']]//a[normalize-space()='Book now']";
```

Con un solo locator se puede reservar cualquier habitación (`Single`, `Double`, etc.) pasando el nombre como parámetro. Lo mismo ocurre con `BUTTON_RESERVE_NOW`, `TIPO_ROOMS` o `MENSAJE_RESERVA_CONFIRMED`.

### Ingreso de fechas robusto
El campo de fecha es un datepicker, y escribir directamente no siempre funciona. `escribirFecha()` selecciona todo (`Ctrl+A`), borra, escribe la fecha y presiona `TAB` para confirmar y cerrar el calendario.

### Esperar a que el calendario se cierre
Antes de hacer clic en **Check Availability** se espera a que el popup del calendario (`react-datepicker-popper`) esté invisible; de lo contrario el popup puede tapar el botón y el clic falla de forma intermitente.

### `scrollAlCentro` antes de interactuar
Los elementos se centran en pantalla con `CommonUtils.scrollAlCentro()` antes de hacer clic. Evita errores de elemento tapado por headers o banners, que eran la causa más común de falsos fallos.

### Esperas explícitas, nunca `Thread.sleep`
Se usan `waitVisibility`, `waitClickable`, `waitPresence` y `waitInvisibility`. Los tiempos se adaptan al comportamiento real de la página y no a un valor fijo.

### Datos compartidos entre pasos
Los servicios guardan `checkinIngresado`, `checkoutIngresado`, `nombreReserva` y `apellidoReserva` como variables estáticas. Esto permite que un paso al final del escenario (ej. verificar en el panel) sepa exactamente qué reserva buscar, sin repetir los datos en el `.feature`.

> Para ejecución paralela, estos valores deberían guardarse con `MyThreadLocal.setData(key, value)` para que cada hilo tenga los suyos (ver la sección de runners).

### Limpieza de datos de prueba
`verificarReservaYLimpiar()` verifica la reserva dentro de un `try` y elimina el dato en el `finally`:

- Si la verificación **pasa**, se limpia y el entorno queda como estaba.
- Si **falla**, igual se limpia, para no dejar reservas basura que rompan la siguiente ejecución.
- Si no hay nada que borrar, no lanza error ni **tapa el fallo original**.

### Mensaje de error claro
Si la reserva no aparece en el panel, el assert dice exactamente cuál faltó: `No se encontró la reserva Pedro Apellido (2026-12-24 a 2026-12-25) en el panel`. Eso ahorra tiempo al analizar un fallo.

### Gherkin en español y por historia de usuario
Los escenarios están en español, con cada feature encabezada por su historia de usuario ("Como... quiero... para...") y tags por nivel (`@smoke`, `@regression`), por funcionalidad (`@admin`, `@reservation`) y por historia (`@HU4`), lo que permite ejecutar solo lo que se necesite.

## Alcance y límites

- La verificación en el panel también es por interfaz: confirma que el dato es
  visible desde otra parte de la aplicación, pero no consulta la base de datos
  directamente.
- Los datos de la reserva se guardan en variables `static`, por lo que los
  tests se ejecutan en forma secuencial (no en paralelo).
- Las fechas de los escenarios son fijas y deben actualizarse cuando caduquen.

---

## Cómo está armado el proyecto

Se sigue el patrón **Page Object Model** en cuatro capas:

```
Feature (Gherkin)  →  Steps  →  Services  →  Constants
   qué se prueba      enlace     cómo se hace   dónde está
```

```
.
├── src
│   ├── main
│   │   ├── java/lippia/web
│   │   │   ├── constants   → locators de cada página
│   │   │   │   ├── HomeConstants
│   │   │   │   ├── LoginConstants
│   │   │   │   ├── ReservationConstants
│   │   │   │   └── RoomsConstants
│   │   │   ├── services    → acciones y validaciones (Page Objects)
│   │   │   │   ├── HomeServices
│   │   │   │   ├── LoginServices
│   │   │   │   ├── ReservationServices
│   │   │   │   └── RoomsServices
│   │   │   ├── steps       → step definitions de Cucumber
│   │   │   │   ├── HomeSteps
│   │   │   │   ├── LoginSteps
│   │   │   │   ├── ReservationSteps
│   │   │   │   └── RoomsSteps
│   │   │   └── utils
│   │   │       └── CommonUtils
│   │   └── resources       → configuración de Lippia y navegadores
│   └── test/resources/features
│       ├── login.feature
│       ├── reservation.feature
│       └── rooms.feature
├── pom.xml
├── testngSecuencial.xml
└── testngParallel.xml
```

| Capa | Responsabilidad | Ejemplo |
|---|---|---|
| **Constants** | Solo guardan locators. Si cambia el HTML, se toca solo acá. | `HomeConstants.INPUT_CHECKIN` |
| **Services** | Una acción de negocio por método; extienden `ActionManager`. | `HomeServices.ingresarCheckin()` |
| **Steps** | Traducen cada frase Gherkin a una llamada a un servicio, sin lógica propia. | `@When("el usuario ingresa Check-in {string}")` |
| **Features** | Describen el comportamiento en lenguaje de negocio. | `reservation.feature` |

**Page Objects por pantalla:** Home (búsqueda y selección de habitación), Reservation (formulario y confirmación), Login y Rooms (panel de administración).

---

## Cómo ejecutarlo

### Requisitos
- **JDK** 1.8 / 14 / 17
- **Maven** (verificá con `mvn --version`)
- **Git**
- **Google Chrome**

### Pasos

```bash
# 1. Clonar el repositorio
git clone https://github.com/warenycialarisai-rgb/automatizacion-web.git
cd automatizacion-web

# 2. Ejecutar todas las pruebas
mvn clean test

```

### Ejecutar solo lo que necesitás (por tags)

| Qué querés correr | Comando |
|---|---|
| Pruebas de humo | `mvn clean test "-Dcucumber.tags=@smoke"` |
| Toda la regresión | `mvn clean test "-Dcucumber.tags=@regression"` |
| Solo el flujo de reserva | `mvn clean test "-Dcucumber.tags=@reservation"` |
| Solo funcionalidades de admin | `mvn clean test "-Dcucumber.tags=@admin"` |
| Un escenario puntual | `mvn clean test "-Dcucumber.tags=@deleteReservation"` |
| Combinar tags | `mvn clean test "-Dcucumber.tags=@admin and @smoke"` |

### Antes de correr: las fechas
Los escenarios usan fechas fijas de diciembre de 2026. **Deben ser futuras** respecto al día de ejecución; si ya pasaron, el calendario las rechaza y las pruebas fallan. Actualizalas en los `.feature` cuando haga falta (usá fechas distintas por escenario).

---

## Configuración

En `src/main/resources` (ver `config.properties`):

| Propiedad | Descripción |
|---|---|
| `web.base.url` | URL base de la aplicación |
| `username` | Usuario administrador |
| `password` | Contraseña del administrador |

**Navegador:** este proyecto usa `WEB_CHROME`, definido en el `pom.xml`:

---

## Reportes

Al terminar la ejecución se genera el reporte en:

target/reports/index.html

---

Basado en el [Lippia Web Sample Project](https://gitlab.com/lippia/products/samples/lippia-web-sample-project).
