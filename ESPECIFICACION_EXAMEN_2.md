# Especificación del Proyecto: Examen II - Arquitectura REST API + Room DB

Este documento especifica los requerimientos de arquitectura, login, sincronización de catálogos locales y la guía detallada de requerimientos funcionales, reglas de negocio y estructuras JSON para los 27 módulos del **Examen II**.

---

## 🏛️ 1. Arquitectura y Funcionamiento General

El proyecto utiliza el **Patrón Repository (Single Source of Truth / Offline-First)** para combinar la persistencia local con una API REST remota.

```mermaid
graph TD
    UI[Activity / ListActivity & CrudActivity] <--> VM[ViewModel]
    VM <--> Repo[Repository]
    Repo <--> DB[(Room Database / DAO)]
    Repo <--> API[Retrofit REST API Services]
```

### Principios de Operación:
1. **Sincronización Inicial de Sesión (Bootstrap)**: Al autenticarse el usuario en la pantalla de Logueo (`LoginActivity`), se consumen los datos de sesión y catálogos globales primarios (ej: Provincias/Tipos de cambio) y se persisten en tablas locales de **Room**.
2. **Carga Automática de Catálogos por Actividad**: 
   > ⚠️ **REQUERIMIENTO OBLIGATORIO**: Una vez iniciada la sesión, **al iniciar la pantalla de cada actividad** (ya sea `ListActivity` o `CrudActivity`), la aplicación **DEBE realizar una llamada a la API REST** para obtener la información actualizada del catálogo maestro correspondiente a dicha actividad (tomando como referencia la matriz de la **Sección 3**). 
   > 
   > Los datos recibidos de la API REST se guardan/actualizan en las tablas de **Room** (`@Upsert`), y la interfaz de usuario (Spinners, CheckBoxes, AutoComplete) lee e ilustra la información observando la base de datos de Room.
3. **Listado con Filtros (`ListActivity`)**:
   - Observa la base de datos Room mediante `Flow` / `LiveData`.
   - Incluye controles UI para filtrado (por nombre, fecha, categoría o estado).
   - Realiza sincronización en segundo plano con `GET /api/{modulo}` para refrescar la base de datos local.
4. **Mantenimiento CRUD (`CrudActivity`)**:
   - Las operaciones de creación (`POST`), edición (`PUT`) y eliminación (`DELETE`) ejecutan primero la petición a la API REST.
   - Al recibir una respuesta exitosa (HTTP `200 OK` o `201 Created`), se actualiza o elimina el registro en la BD de Room.

---

## 🔑 2. Especificación de la Pantalla de Logueo (`LoginActivity`)

### Requerimientos Funcionales:
- Formulario de entrada con campos de **Usuario / Correo** y **Contraseña**.
- Validación de campos requeridos antes de enviar la petición.
- Consumo del servicio de autenticación REST API.
- Guardado de la sesión y catálogos en Room al autenticarse exitosamente.

### Endpoint API REST:
- **POST** `/api/auth/login`

### Datos Esperados (Petición - Request):
```json
{
  "username": "estudiante@utn.ac.cr",
  "password": "Password123!"
}
```

### Datos Esperados (Respuesta Exitosa - Response 200 OK):
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": "USR-001",
    "name": "Juan Pérez",
    "email": "estudiante@utn.ac.cr",
    "role": "ADMIN"
  },
  "catalogs": {
    "currencies": [
      { "code": "CRC", "rate": 1.0 },
      { "code": "USD", "rate": 515.50 }
    ]
  }
}
```

### Persistencia Local en Room:
- **Tabla `user_session`**: Almacena `token`, `userId`, `name`, `email` y `role`.
- **Tabla `master_catalogs`**: Almacena los catálogos clave-valor y tipos de cambio descargados.

---

## 🗺️ 2.1. Especificación del Catálogo Territorial (Provincias, Cantones y Distritos)

Para la gestión de direcciones y ubicaciones geográficas en módulos como Clientes (`Cli`), Envíos (`Ship`), Alquileres (`Rent`), Eventos (`Eve`) y Lecturas de Agua (`Wat`), se requiere la descarga y persistencia del **Catálogo Territorial Completo**.

### Endpoint API REST dedicado:
- **GET** `/api/territory/hierarchy`

### Estructura de Tablas en Room:
```kotlin
@Entity(tableName = "tbl_provincias")
data class ProvinceEntity(
    @PrimaryKey val id: String,
    val name: String
)

@Entity(
    tableName = "tbl_cantones",
    foreignKeys = [
        ForeignKey(
            entity = ProvinceEntity::class,
            parentColumns = ["id"],
            childColumns = ["provinceId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CantonEntity(
    @PrimaryKey val id: String,
    val provinceId: String,
    val name: String
)

@Entity(
    tableName = "tbl_distritos",
    foreignKeys = [
        ForeignKey(
            entity = CantonEntity::class,
            parentColumns = ["id"],
            childColumns = ["cantonId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class DistrictEntity(
    @PrimaryKey val id: String,
    val cantonId: String,
    val name: String
)
```

### Uso Práctico en las Activities (Spinners en Cascadas):
1. **Spinner Provincias**: Observa `tbl_provincias` desde Room con `getAllProvinces()`.
2. **Spinner Cantones**: Al seleccionar una provincia, filtra `tbl_cantones` desde Room con `getCantonsByProvince(provinceId)`.
3. **Spinner Distritos**: Al seleccionar un cantón, filtra `tbl_distritos` desde Room con `getDistrictsByCanton(cantonId)`.

---

## 📊 3. Cuadro de Catálogos Maestros a Guardar en Room por Activity

> 📌 **Flujo de Ejecución por Activity**: 
> Cuando el usuario inicia sesión y abre cualquier Activity (`onCreate` / `onResume`), la Activity debe llamar a `ViewModel.fetchCatalog()`, la cual realiza una petición HTTP `GET` al endpoint del catálogo de su módulo. El Repository guarda la respuesta en Room (`@Upsert`) y los Spinners/desplegables de la UI se pueblan observando la base de datos local de Room.

| # | Módulo / Activity | Catálogos Maestros en Room (`@Entity`) | Endpoint REST API del Catálogo | Uso Práctico en la Activity |
|---|---|---|---|---|
| 1 | **`App`** (Citas) | `tbl_especialidades`, `tbl_doctores` | `GET /api/appointments/catalog` | Llenar Spinner de especialidades y seleccionar médico. |
| 2 | **`Bid`** (Subastas) | `tbl_articulos`, `tbl_incremento_minimo` | `GET /api/bids/catalog` | Cargar Spinner de artículos y validar monto de oferta. |
| 3 | **`Cli`** (Clientes) | `tbl_provincias`, `tbl_cantones`, `tbl_distritos`, `tbl_servicios` | `GET /api/clients/catalog` | Spinners en cascada de provincia/cantón/distrito y CheckBoxes de servicios. |
| 4 | **`Dash`** (Dashboard) | `tbl_tipos_aporte`, `tbl_ano_fiscal` | `GET /api/dashboard/catalog` | Cargar tipo de aporte y validar el año fiscal activo. |
| 5 | **`Ens`** (Ensayos Lab) | `tbl_tipos_ensayo`, `tbl_rangos_tolerancia` | `GET /api/lab-tests/catalog` | Seleccionar tipo de ensayo y evaluar límites de aprobación. |
| 6 | **`Eve`** (Eventos) | `tbl_provincias`, `tbl_sedes_eventos`, `tbl_categorias_evento` | `GET /api/events/catalog` | Llenar Spinner de sedes, filtrar ubicación y consultar aforo máximo. |
| 7 | **`Exch`** (Cambio Divisas) | `tbl_monedas`, `tbl_tasas_cambio` | `GET /api/exchanges/catalog` | Llenar Spinners de moneda y calcular conversión con la tasa local. |
| 8 | **`Fli`** (Vuelos) | `tbl_aeropuertos`, `tbl_modelos_avion` | `GET /api/flights/catalog` | Spinners de origen/destino y validar capacidad de pasajeros. |
| 9 | **`Inv`** (Inventario) | `tbl_categorias_prod`, `tbl_bodegas` | `GET /api/inventory/catalog` | Llenar Spinners de categoría y ubicación en bodega. |
| 10 | **`Lib`** (Biblioteca) | `tbl_generos_literarios`, `tbl_politica_prestamo` | `GET /api/books/catalog` | Cargar géneros y calcular la fecha de devolución predeterminada. |
| 11 | **`Lic`** (Licencias) | `tbl_tipos_licencia`, `tbl_vigencia_anos` | `GET /api/licenses/catalog` | Spinner de tipo de licencia y calcular vencimiento según vigencia. |
| 12 | **`Mark`** (Marketing) | `tbl_canales_difusion`, `tbl_limites_presupuesto` | `GET /api/campaigns/catalog` | Spinner de canales y validar si excede el presupuesto permitido. |
| 13 | **`Med`** (Medicamentos) | `tbl_farmacos`, `tbl_vias_administracion` | `GET /api/prescriptions/catalog` | Autocompletar nombre de fármaco y vías de administración. |
| 14 | **`Notif`** (Notificaciones) | `tbl_prioridades`, `tbl_canales_envio` | `GET /api/notifications/catalog` | Llenar Spinners de prioridad (Baja/Media/Alta) y canal de envío. |
| 15 | **`Pay`** (Planilla) | `tbl_puestos`, `tbl_porcentajes_ley` | `GET /api/payroll/catalog` | Autocompletar puesto y calcular deducciones de ley activas. |
| 16 | **`Payen`** (Seguros) | `tbl_aseguradoras`, `tbl_coberturas_base` | `GET /api/insurance-payments/catalog` | Spinner de aseguradoras y validar que la prima cubra la base. |
| 17 | **`Pha`** (Farmacia) | `tbl_laboratorios`, `tbl_condiciones_almacen` | `GET /api/pharmacy-stock/catalog` | Spinners de laboratorio y rangos de temperatura permitidos. |
| 18 | **`Prod`** (Productos) | `tbl_categorias_prod`, `tbl_tarifas_iva` | `GET /api/products/catalog` | Cargar tarifas de IVA (13%, 4%) y calcular el precio total. |
| 19 | **`Recru`** (Reclutamiento) | `tbl_vacantes`, `tbl_grados_academicos` | `GET /api/recruitment/catalog` | Spinners de puestos vacantes y grado académico exigido. |
| 20 | **`Recy`** (Reciclaje) | `tbl_materiales_reciclables`, `tbl_puntos_kg` | `GET /api/recycling/catalog` | Spinner de material y cálculo de puntos por Kilogramo. |
| 21 | **`Rent`** (Alquileres) | `tbl_provincias`, `tbl_propiedades`, `tbl_porcentaje_deposito` | `GET /api/rentals/catalog` | Spinners de ubicación/inmuebles y depósito mínimo exigido. |
| 22 | **`Ship`** (Envíos) | `tbl_provincias`, `tbl_cantones`, `tbl_distritos`, `tbl_tarifas_envio` | `GET /api/shipments/catalog` | Spinners en cascada de destino y cálculo del costo de envío. |
| 23 | **`Sin`** (Sinpe Móvil) | `tbl_bancos`, `tbl_limites_sinpe` | `GET /api/sinpe-transactions/catalog` | Spinner de entidad bancaria y validación de límite diario. |
| 24 | **`Train`** (Capacitaciones)| `tbl_cursos`, `tbl_nota_minima` | `GET /api/trainings/catalog` | Spinner de cursos y validación de nota mínima de aprobación. |
| 25 | **`Vac`** (Vacunas) | `tbl_catalogo_vacunas`, `tbl_intervalo_refuerzo` | `GET /api/vaccinations/catalog` | Autocompletar dosis requeridas y fecha de próximo refuerzo. |
| 26 | **`Veh`** (Vehículos) | `tbl_marcas`, `tbl_combustibles` | `GET /api/vehicles/catalog` | Spinners de marcas de autos y tipo de combustible. |
| 27 | **`Wat`** (Lecturas Agua) | `tbl_provincias`, `tbl_sectores_medidor`, `tbl_tarifa_m3` | `GET /api/water-readings/catalog` | Spinners de sector/ubicación y calcular monto según el consumo en $m^3$. |

---

## 📋 4. Requerimientos, Reglas de Negocio y Datos Esperados por Módulo

---

### 1. Módulo: Citas Médicas (`AppCrudActivity` / `AppListActivity`)
* **ListActivity**: Listado de citas ordenadas por fecha. Filtro por especialidad médica y por nombre de paciente.
* **CrudActivity**: Formulario de registro y edición de cita médica.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/appointments/catalog` y guarda los doctores/especialidades en Room.
  - `appointmentDateTime` debe ser posterior a la fecha y hora actual (`isAfter(now)`).
  - El médico y la especialidad se leen de la tabla de catálogos de Room (`tbl_doctores`, `tbl_especialidades`).
  - No se permiten citas duplicadas para el mismo paciente en el mismo horario.
* **Endpoints REST API**:
  - `GET /api/appointments/catalog` (Catálogo Maestro)
  - `GET /api/appointments`
  - `POST /api/appointments`
  - `PUT /api/appointments/{id}`
  - `DELETE /api/appointments/{id}`
* **JSON Esperado**:
```json
{
  "id": "APP-001",
  "name": "Carlos Ruiz",
  "doctorName": "Dra. Ana López",
  "specialty": "Pediatría",
  "appointmentDateTime": "2025-04-15 10:30"
}
```

---

### 2. Módulo: Subastas / Ofertas (`BidCrudActivity` / `BidListActivity`)
* **ListActivity**: Listado de ofertas registradas. Filtro por código de artículo (`articleCode`) y por estado adjudicado (`awarded`).
* **CrudActivity**: Registro y actualización de ofertas sobre un artículo.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/bids/catalog` para actualizar los artículos en Room.
  - `bidAmount` debe ser estrictamente mayor que la oferta máxima previa guardada para ese artículo.
  - La fecha de la oferta (`bidDateTime`) debe ser menor o igual a la actual.
  - `articleCode` se selecciona desde la tabla maestra `tbl_articulos` de Room.
* **Endpoints REST API**:
  - `GET /api/bids/catalog` (Catálogo Maestro)
  - `GET /api/bids`
  - `POST /api/bids`
  - `PUT /api/bids/{id}`
  - `DELETE /api/bids/{id}`
* **JSON Esperado**:
```json
{
  "id": "BID-101",
  "name": "María Fernández",
  "articleCode": "ART-002",
  "description": "Oferta por consola retro",
  "bidAmount": 150.00,
  "awarded": false,
  "bidDateTime": "2025-03-20 14:00"
}
```

---

### 3. Módulo: Clientes Empresa (`CliCrudActivity` / `CliListActivity`)
* **ListActivity**: Lista de clientes corporativos. Filtro por provincia y por nombre de la empresa.
* **CrudActivity**: Gestión de perfil de cliente y servicios contratados.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/clients/catalog` para sincronizar los servicios y el territorio en Room.
  - `corporateId` (Cédula jurídica) es requerida y debe cumplir con el formato de 10 dígitos.
  - La provincia, cantón y distrito se seleccionan usando los Spinners en cascada alimentados por las tablas `tbl_provincias`, `tbl_cantones` y `tbl_distritos` de Room.
  - Debe seleccionar al menos un servicio contratado (`Consultoría`, `Soporte`, `Desarrollo`, `Mantenimiento`).
* **Endpoints REST API**:
  - `GET /api/clients/catalog` (Catálogo Maestro)
  - `GET /api/clients`
  - `POST /api/clients`
  - `PUT /api/clients/{id}`
  - `DELETE /api/clients/{id}`
* **JSON Esperado**:
```json
{
  "id": "CLI-501",
  "companyName": "Tech Solutions CR",
  "corporateId": "3101123456",
  "province": "San José",
  "canton": "Escazú",
  "district": "San Rafael",
  "services": ["Desarrollo", "Soporte"]
}
```

---

### 4. Módulo: Dashboard de Contribuciones (`DashCrudActivity` / `DashListActivity`)
* **ListActivity**: Registro de contribuciones por persona. Filtro por mes y año.
* **CrudActivity**: Registro de aportes financieros.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/dashboard/catalog` para actualizar tipos de aporte y el año fiscal en Room.
  - `month` debe estar en el rango de 1 a 12.
  - `year` debe corresponder al año fiscal activo guardado en el catálogo maestro `tbl_ano_fiscal` en Room.
  - Combinación única de persona + mes + año (no se permiten duplicados en el mismo período).
* **Endpoints REST API**:
  - `GET /api/dashboard/catalog` (Catálogo Maestro)
  - `GET /api/dashboard`
  - `POST /api/dashboard`
  - `PUT /api/dashboard/{id}`
  - `DELETE /api/dashboard/{id}`
* **JSON Esperado**:
```json
{
  "id": "DASH-005",
  "name": "Laura Gómez",
  "contributionsTotal": 450.00,
  "month": 3,
  "year": 2025
}
```

---

### 5. Módulo: Ensayos de Laboratorio (`EnsCrudActivity` / `EnsListActivity`)
* **ListActivity**: Lista de ensayos clínicos/industriales. Filtro por estado (Aprobado/Rechazado) y por tipo de ensayo.
* **CrudActivity**: Registro de resultados de laboratorio.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/lab-tests/catalog` para sincronizar los tipos de ensayo y rangos de tolerancia en Room.
  - `resultValue` es un número flotante/decimal de alta precisión.
  - Se consulta en Room la tabla `tbl_rangos_tolerancia`: si `resultValue` está dentro del mínimo y máximo permitido, `approved` se marca automáticamente como `true`.
* **Endpoints REST API**:
  - `GET /api/lab-tests/catalog` (Catálogo Maestro)
  - `GET /api/lab-tests`
  - `POST /api/lab-tests`
  - `PUT /api/lab-tests/{id}`
  - `DELETE /api/lab-tests/{id}`
* **JSON Esperado**:
```json
{
  "id": "ENS-88",
  "testName": "Prueba de PH",
  "sampleCode": "SMP-2025-A",
  "resultValue": 7.35,
  "approved": true
}
```

---

### 6. Módulo: Gestión de Eventos (`EveCrudActivity` / `EveListActivity`)
* **ListActivity**: Listado de eventos programados. Filtro por fecha de evento y por lugar.
* **CrudActivity**: Creación y modificación de eventos.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/events/catalog` para actualizar las sedes y aforos en Room.
  - La provincia y la sede del evento se seleccionan de las tablas `tbl_provincias` y `tbl_sedes_eventos` en Room.
  - El aforo registrado no puede superar la capacidad máxima configurada en la BD para esa sede.
  - La fecha del evento debe ser posterior a la actual.
* **Endpoints REST API**:
  - `GET /api/events/catalog` (Catálogo Maestro)
  - `GET /api/events`
  - `POST /api/events`
  - `PUT /api/events/{id}`
  - `DELETE /api/events/{id}`
* **JSON Esperado**:
```json
{
  "id": "EVE-10",
  "eventName": "Congreso de IA",
  "location": "Auditorio Principal",
  "province": "San José",
  "capacity": 250,
  "eventDate": "2025-06-20 09:00"
}
```

---

### 7. Módulo: Cambio de Divisas (`ExchCrudActivity` / `ExchListActivity`)
* **ListActivity**: Historial de transacciones de cambio. Filtro por moneda origen/destino.
* **CrudActivity**: Registro de compra/venta de divisas.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/exchanges/catalog` para traer las tasas oficiales actualizadas a Room.
  - Obtiene las monedas disponibles y la tasa de cambio oficial directamente de la tabla `tbl_tasas_cambio` en Room.
  - Si la transacción es CRC -> USD, se calcula `montoOriginal / tasa`. Si es USD -> CRC, se calcula `montoOriginal * tasa`.
  - El resultado debe conservar precisión a 2 decimales.
* **Endpoints REST API**:
  - `GET /api/exchanges/catalog` (Catálogo Maestro)
  - `GET /api/exchanges`
  - `POST /api/exchanges`
  - `PUT /api/exchanges/{id}`
  - `DELETE /api/exchanges/{id}`
* **JSON Esperado**:
```json
{
  "id": "EXC-302",
  "originCurrency": "CRC",
  "targetCurrency": "USD",
  "amountOriginal": 51550.00,
  "exchangeRate": 515.50,
  "amountConverted": 100.00
}
```

---

### 8. Módulo: Gestión de Vuelos (`FliCrudActivity` / `FliListActivity`)
* **ListActivity**: Listado de vuelos comerciales. Filtro por origen y destino.
* **CrudActivity**: Configuración de vuelos.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/flights/catalog` para cargar aeropuertos y modelos de avión a Room.
  - `origin` y `destination` deben ser ciudades distintas.
  - El modelo de avión se selecciona de `tbl_modelos_avion` en Room.
  - `totalPassengers` no puede sobrepasar la capacidad total del modelo de avión seleccionado.
* **Endpoints REST API**:
  - `GET /api/flights/catalog` (Catálogo Maestro)
  - `GET /api/flights`
  - `POST /api/flights`
  - `PUT /api/flights/{id}`
  - `DELETE /api/flights/{id}`
* **JSON Esperado**:
```json
{
  "id": "FLI-707",
  "flightNumber": "AV-640",
  "origin": "San José (SJO)",
  "destination": "Bogotá (BOG)",
  "totalPassengers": 160,
  "seatsAvailable": 20
}
```

---

### 9. Módulo: Control de Inventario (`InvCrudActivity` / `InvListActivity`)
* **ListActivity**: Productos en bodega. Filtro por categoría y alerta de stock bajo.
* **CrudActivity**: Administración de existencias.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/inventory/catalog` para actualizar las bodegas y categorías en Room.
  - `barcode` es único y obligatorio.
  - Si `currentStock <= minStock`, la aplicación debe activar el indicador de alerta de reabastecimiento en la BD Room.
* **Endpoints REST API**:
  - `GET /api/inventory/catalog` (Catálogo Maestro)
  - `GET /api/inventory`
  - `POST /api/inventory`
  - `PUT /api/inventory/{id}`
  - `DELETE /api/inventory/{id}`
* **JSON Esperado**:
```json
{
  "id": "INV-042",
  "barcode": "7441001234567",
  "productName": "Monitor LED 24",
  "currentStock": 5,
  "minStock": 10
}
```

---

### 10. Módulo: Biblioteca y Libros (`LibCrudActivity` / `LibListActivity`)
* **ListActivity**: Catálogo de libros. Filtro por género y autor.
* **CrudActivity**: Registro de libros y políticas de préstamo.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/books/catalog` para traer géneros y reglas de préstamo a Room.
  - `publishYear` debe ser un año válido entre 1500 y el año actual.
  - `pages` debe ser estrictamente mayor a 0.
  - Los días de préstamo sugeridos se leen de la tabla `tbl_politica_prestamo` en Room según el género del libro.
* **Endpoints REST API**:
  - `GET /api/books/catalog` (Catálogo Maestro)
  - `GET /api/books`
  - `POST /api/books`
  - `PUT /api/books/{id}`
  - `DELETE /api/books/{id}`
* **JSON Esperado**:
```json
{
  "id": "LIB-901",
  "title": "Cien Años de Soledad",
  "author": "Gabriel García Márquez",
  "isbn": "978-0307474728",
  "pages": 417,
  "publishYear": 1967
}
```

---

### 11. Módulo: Licencias de Conducir (`LicCrudActivity` / `LicListActivity`)
* **ListActivity**: Licencias emitidas. Filtro por tipo de licencia y cédula.
* **CrudActivity**: Emisión y renovación de licencias.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/licenses/catalog` para obtener tipos de licencia y vigencias a Room.
  - `idCard` debe cumplir con el formato de cédula física (exactamente 9 dígitos).
  - El tipo de licencia (A1, B1, C1, etc.) se carga desde `tbl_tipos_licencia` en Room.
  - La fecha de vencimiento (`expirationDate`) se calcula automáticamente sumando los años de vigencia configurados en Room a la fecha de emisión (`issueDate`).
* **Endpoints REST API**:
  - `GET /api/licenses/catalog` (Catálogo Maestro)
  - `GET /api/licenses`
  - `POST /api/licenses`
  - `PUT /api/licenses/{id}`
  - `DELETE /api/licenses/{id}`
* **JSON Esperado**:
```json
{
  "id": "LIC-33",
  "idCard": "112340567",
  "licenseType": "B1",
  "issueDate": "2025-01-10",
  "expirationDate": "2028-01-10"
}
```

---

### 12. Módulo: Marketing y Campañas (`MarkCrudActivity` / `MarkListActivity`)
* **ListActivity**: Campañas publicitarias. Filtro por canal de difusión y estado activo.
* **CrudActivity**: Registro de presupuestos y gastos de campaña.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/campaigns/catalog` para actualizar canales y límites a Room.
  - `actualExpense` no debe superar el `budget` configurado para la campaña.
  - La fecha de fin debe ser posterior a la fecha de inicio.
  - `channel` se valida contra el límite de presupuesto por canal guardado en Room.
* **Endpoints REST API**:
  - `GET /api/campaigns/catalog` (Catálogo Maestro)
  - `GET /api/campaigns`
  - `POST /api/campaigns`
  - `PUT /api/campaigns/{id}`
  - `DELETE /api/campaigns/{id}`
* **JSON Esperado**:
```json
{
  "id": "MAR-007",
  "campaignName": "Verano 2025",
  "channel": "Redes Sociales",
  "budget": 2000.00,
  "actualExpense": 1450.00,
  "active": true
}
```

---

### 13. Módulo: Medicamentos y Prescripciones (`MedCrudActivity` / `MedListActivity`)
* **ListActivity**: Recetas médicas activas. Filtro por paciente y por requerimiento de receta.
* **CrudActivity**: Registro de recetas y dosis.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/prescriptions/catalog` para traer los fármacos y vías de administración a Room.
  - `intervalHours` debe ser mayor a 0. El cálculo de tomas diarias se realiza como `24 / intervalHours`.
  - El nombre del fármaco y vía de administración se obtienen de la tabla maestra `tbl_farmacos` en Room.
* **Endpoints REST API**:
  - `GET /api/prescriptions/catalog` (Catálogo Maestro)
  - `GET /api/prescriptions`
  - `POST /api/prescriptions`
  - `PUT /api/prescriptions/{id}`
  - `DELETE /api/prescriptions/{id}`
* **JSON Esperado**:
```json
{
  "id": "MED-555",
  "patientName": "Roberto Solís",
  "medication": "Amoxicilina 500mg",
  "intervalHours": 8,
  "requiresPrescription": true
}
```

---

### 14. Módulo: Notificaciones del Sistema (`NotifCrudActivity` / `NotifListActivity`)
* **ListActivity**: Historial de notificaciones. Filtro por nivel de prioridad (Baja, Media, Alta, Crítica).
* **CrudActivity**: Creación de notificaciones globales.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/notifications/catalog` para actualizar prioridades y canales a Room.
  - La prioridad se lee de `tbl_prioridades` en Room y asigna correctamente la posición del Spinner.
  - La descripción debe tener una longitud mínima de 10 caracteres.
* **Endpoints REST API**:
  - `GET /api/notifications/catalog` (Catálogo Maestro)
  - `GET /api/notifications`
  - `POST /api/notifications`
  - `PUT /api/notifications/{id}`
  - `DELETE /api/notifications/{id}`
* **JSON Esperado**:
```json
{
  "id": "NTF-012",
  "title": "Mantenimiento Programado",
  "message": "El servidor estará fuera de línea de 2am a 4am.",
  "priority": "Alta",
  "read": false
}
```

---

### 15. Módulo: Planilla y Salarios (`PayCrudActivity` / `PayListActivity`)
* **ListActivity**: Registro de pagos de salario. Filtro por puesto y rango salarial.
* **CrudActivity**: Cálculo de liquidación de salario.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/payroll/catalog` para traer los % de ley e impuestos a Room.
  - `extraHours` debe ser mayor o igual a 0.
  - Los porcentajes de deducciones de ley (CCSS, Renta) se leen de `tbl_porcentajes_ley` en Room.
  - `netSalary` se calcula como: `grossSalary + (extraHours * tarifaExtra) - deducciones`.
* **Endpoints REST API**:
  - `GET /api/payroll/catalog` (Catálogo Maestro)
  - `GET /api/payroll`
  - `POST /api/payroll`
  - `PUT /api/payroll/{id}`
  - `DELETE /api/payroll/{id}`
* **JSON Esperado**:
```json
{
  "id": "PAY-801",
  "employeeName": "Esteban Vargas",
  "position": "Desarrollador Senior",
  "grossSalary": 1200000.00,
  "extraHours": 5,
  "deductions": 128040.00,
  "netSalary": 1121960.00
}
```

---

### 16. Módulo: Pagos de Pólizas de Seguro (`PayenCrudActivity` / `PayenListActivity`)
* **ListActivity**: Registro de pólizas contratadas. Filtro por aseguradora.
* **CrudActivity**: Mantenimiento de contratos de pólizas.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/insurance-payments/catalog` para actualizar aseguradoras y coberturas en Room.
  - La aseguradora y la cobertura base se obtienen de `tbl_aseguradoras` en Room.
  - La prima del seguro (`premium`) debe ser estrictamente menor que el monto total de cobertura (`coverage`).
* **Endpoints REST API**:
  - `GET /api/insurance-payments/catalog` (Catálogo Maestro)
  - `GET /api/insurance-payments`
  - `POST /api/insurance-payments`
  - `PUT /api/insurance-payments/{id}`
  - `DELETE /api/insurance-payments/{id}`
* **JSON Esperado**:
```json
{
  "id": "INS-404",
  "policyNumber": "POL-99283",
  "insuredName": "Beatriz Castro",
  "insurer": "INS",
  "premium": 35000.00,
  "coverage": 15000000.00
}
```

---

### 17. Módulo: Control de Farmacia (`PhaCrudActivity` / `PhaListActivity`)
* **ListActivity**: Stock de farmacia. Filtro por medicamento y por estado vencido/vigente.
* **CrudActivity**: Entrada de medicamentos a farmacia.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/pharmacy-stock/catalog` para traer laboratorios y condiciones a Room.
  - La fecha de vencimiento (`expirationDate`) debe ser estrictamente posterior a la fecha actual.
  - Si la condición de almacenamiento leída de Room es `"Refrigerado"`, la temperatura debe estar entre 2°C y 8°C.
* **Endpoints REST API**:
  - `GET /api/pharmacy-stock/catalog` (Catálogo Maestro)
  - `GET /api/pharmacy-stock`
  - `POST /api/pharmacy-stock`
  - `PUT /api/pharmacy-stock/{id}`
  - `DELETE /api/pharmacy-stock/{id}`
* **JSON Esperado**:
```json
{
  "id": "PHA-112",
  "drugName": "Insulina NPH",
  "batchNumber": "LOTE-2024-X",
  "storageCondition": "Refrigerado",
  "storageTemp": 4.5,
  "expirationDate": "2026-08-30"
}
```

---

### 18. Módulo: Catálogo de Productos (`ProdCrudActivity` / `ProdListActivity`)
* **ListActivity**: Listado de productos. Filtro por categoría y precio.
* **CrudActivity**: Mantenimiento de catálogo de productos.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/products/catalog` para sincronizar las tarifas de IVA en Room.
  - `barcode` es requerido.
  - El porcentaje de IVA se selecciona del catálogo `tbl_tarifas_iva` en Room (ej: 13%).
  - `finalPrice` se calcula como `price + (price * (tarifaIva / 100))`.
* **Endpoints REST API**:
  - `GET /api/products/catalog` (Catálogo Maestro)
  - `GET /api/products`
  - `POST /api/products`
  - `PUT /api/products/{id}`
  - `DELETE /api/products/{id}`
* **JSON Esperado**:
```json
{
  "id": "PRD-202",
  "productCode": "7441000111",
  "name": "Café Molido 500g",
  "price": 3000.00,
  "taxRate": 13.0,
  "finalPrice": 3390.00
}
```

---

### 19. Módulo: Reclutamiento y Selección (`RecruCrudActivity` / `RecruListActivity`)
* **ListActivity**: Registro de postulantes. Filtro por puesto vacante y años de experiencia.
* **CrudActivity**: Gestión de hojas de vida.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/recruitment/catalog` para actualizar vacantes y grados académicos a Room.
  - `expYears` debe ser mayor o igual a 0.
  - El correo electrónico del postulante se valida en el campo `txtEmail` comprobando que contenga `"@"` y `"."`.
  - Los puestos vacantes se cargan desde la tabla de Room `tbl_puestos_vacantes`.
* **Endpoints REST API**:
  - `GET /api/recruitment/catalog` (Catálogo Maestro)
  - `GET /api/recruitment`
  - `POST /api/recruitment`
  - `PUT /api/recruitment/{id}`
  - `DELETE /api/recruitment/{id}`
* **JSON Esperado**:
```json
{
  "id": "REC-050",
  "applicantName": "Kevin Morales",
  "email": "kevin@gmail.com",
  "position": "Analista de Datos",
  "expYears": 4,
  "status": "Entrevistado"
}
```

---

### 20. Módulo: Centro de Reciclaje (`RecyCrudActivity` / `RecyListActivity`)
* **ListActivity**: Entregas de material reciclable. Filtro por tipo de material.
* **CrudActivity**: Registro de pesaje y acumulación de puntos.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/recycling/catalog` para sincronizar las tasas de puntos por Kg en Room.
  - El tipo de material (Plástico, Vidrio, Cartón, Aluminio) se lee de `tbl_materiales_reciclables` en Room.
  - `pointsEarned` se calcula multiplicando `weightKg * puntosPorKg` (obtenido de la tabla en Room).
* **Endpoints REST API**:
  - `GET /api/recycling/catalog` (Catálogo Maestro)
  - `GET /api/recycling`
  - `POST /api/recycling`
  - `PUT /api/recycling/{id}`
  - `DELETE /api/recycling/{id}`
* **JSON Esperado**:
```json
{
  "id": "RCY-301",
  "centerName": "Centro Verde Cartago",
  "materialType": "Plástico",
  "weightKg": 12.5,
  "pointsEarned": 125.0
}
```

---

### 21. Módulo: Gestión de Alquileres (`RentCrudActivity` / `RentListActivity`)
* **ListActivity**: Contratos de arrendamiento. Filtro por provincia/propiedad y por rango de precio.
* **CrudActivity**: Registro de contratos de alquiler.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/rentals/catalog` para traer propiedades y % de depósito a Room.
  - `endDate` debe ser posterior a `startDate`. Los días totales de alquiler se calculan como `endDate - startDate`.
  - La provincia y la propiedad se leen de `tbl_provincias` y `tbl_propiedades` en Room.
  - El depósito de garantía (`deposit`) debe ser al menos el porcentaje mínimo exigido (ej. 50% de la renta mensual) según la regla en `tbl_porcentaje_deposito` de Room.
* **Endpoints REST API**:
  - `GET /api/rentals/catalog` (Catálogo Maestro)
  - `GET /api/rentals`
  - `POST /api/rentals`
  - `PUT /api/rentals/{id}`
  - `DELETE /api/rentals/{id}`
* **JSON Esperado**:
```json
{
  "id": "RNT-109",
  "tenantName": "Sofía Rojas",
  "province": "San José",
  "propertyCode": "DEP-202",
  "monthlyRent": 350000.00,
  "deposit": 175000.00,
  "startDate": "2025-02-01",
  "endDate": "2026-02-01"
}
```

---

### 22. Módulo: Envíos y Paquetes (`ShipCrudActivity` / `ShipListActivity`)
* **ListActivity**: Guías de envío. Filtro por provincia de destino y estado.
* **CrudActivity**: Creación de guías de despacho.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/shipments/catalog` para actualizar tarifas por zona en Room.
  - La provincia, cantón y distrito de destino se seleccionan usando los Spinners en cascada desde Room (`tbl_provincias`, `tbl_cantones`, `tbl_distritos`).
  - La tarifa base y el costo por Kg extra se consultan en `tbl_tarifas_envio` de Room según la provincia.
  - `shippingCost = tarifaBase + (weightKg * costoKgExtra)`.
* **Endpoints REST API**:
  - `GET /api/shipments/catalog` (Catálogo Maestro)
  - `GET /api/shipments`
  - `POST /api/shipments`
  - `PUT /api/shipments/{id}`
  - `DELETE /api/shipments/{id}`
* **JSON Esperado**:
```json
{
  "id": "SHP-990",
  "trackingNumber": "CR-884920",
  "recipient": "Gabriel Solano",
  "province": "Puntarenas",
  "canton": "Puntarenas",
  "district": "Chacarita",
  "weightKg": 3.2,
  "shippingCost": 4500.00
}
```

---

### 23. Módulo: Sinpe Móvil (`SinCrudActivity` / `SinListActivity`)
* **ListActivity**: Historial de transferencias Sinpe. Filtro por número de teléfono.
* **CrudActivity**: Registro de transferencias rápidas.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/sinpe-transactions/catalog` para actualizar los bancos y el límite diario en Room.
  - `originPhone` y `recipientPhone` deben tener exactamente 8 dígitos y ser diferentes entre sí.
  - `amount` debe ser mayor a 0 y no sobrepasar el límite máximo diario (`100,000` colones) almacenado en `tbl_limites_sinpe` de Room.
  - `sinpeDateTime` se asigna con la fecha y hora actual de la transacción.
* **Endpoints REST API**:
  - `GET /api/sinpe-transactions/catalog` (Catálogo Maestro)
  - `GET /api/sinpe-transactions`
  - `POST /api/sinpe-transactions`
  - `PUT /api/sinpe-transactions/{id}`
  - `DELETE /api/sinpe-transactions/{id}`
* **JSON Esperado**:
```json
{
  "id": "SIN-771",
  "originPhone": "88881111",
  "recipientPhone": "87654321",
  "recipientName": "Mariana Mora",
  "amount": 15000.00,
  "sinpeDateTime": "2025-03-29 11:20"
}
```

---

### 24. Módulo: Capacitaciones y Cursos (`TrainCrudActivity` / `TrainListActivity`)
* **ListActivity**: Registro de capacitaciones. Filtro por curso e instructor.
* **CrudActivity**: Registro de cursos y notas.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/trainings/catalog` para actualizar la lista de cursos a Room.
  - `hours` debe ser un entero válido leído con `.toIntOrNull()`.
  - La nota de aprobación (`passingGrade`) debe ser `>= 70` (o la nota mínima almacenada en la tabla `tbl_nota_minima` de Room). Si es menor, se marca el curso como Reprobado.
* **Endpoints REST API**:
  - `GET /api/trainings/catalog` (Catálogo Maestro)
  - `GET /api/trainings`
  - `POST /api/trainings`
  - `PUT /api/trainings/{id}`
  - `DELETE /api/trainings/{id}`
* **JSON Esperado**:
```json
{
  "id": "TRN-040",
  "courseName": "Android Kotlin Avanzado",
  "instructor": "Ing. Ricardo Calvo",
  "hours": 40,
  "grade": 85.0,
  "approved": true
}
```

---

### 25. Módulo: Vacunación (`VacCrudActivity` / `VacListActivity`)
* **ListActivity**: Carné de vacunas. Filtro por tipo de vacuna y por paciente.
* **CrudActivity**: Registro de dosis de vacunas.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/vaccinations/catalog` para traer las vacunas y sus intervalos a Room.
  - `appliedDoses` debe ser menor o igual que la cantidad total de dosis configuradas en el catálogo de vacunas `tbl_catalogo_vacunas` en Room.
  - La fecha de la próxima dosis de refuerzo (`nextDoseDate`) se calcula sumando el intervalo de meses configurado en Room a la fecha actual (`now().plusMonths(mesesRefuerzo)`).
* **Endpoints REST API**:
  - `GET /api/vaccinations/catalog` (Catálogo Maestro)
  - `GET /api/vaccinations`
  - `POST /api/vaccinations`
  - `PUT /api/vaccinations/{id}`
  - `DELETE /api/vaccinations/{id}`
* **JSON Esperado**:
```json
{
  "id": "VAC-101",
  "patientName": "Elena Monge",
  "vaccineName": "Tetánica",
  "appliedDoses": 1,
  "totalDoses": 3,
  "nextDoseDate": "2025-09-29"
}
```

---

### 26. Módulo: Flotilla de Vehículos (`VehCrudActivity` / `VehListActivity`)
* **ListActivity**: Listado de vehículos. Filtro por marca y tipo de combustible.
* **CrudActivity**: Control de activos de transporte.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/vehicles/catalog` para actualizar marcas y combustibles a Room.
  - `licensePlate` se valida con expresión regular para placas costarricenses (`^\d{6}$` o `^[A-Z]{2,3}-\d{3,6}$`).
  - `passengerCapacity` debe ser estrictamente mayor a 0.
  - Marcas y tipos de combustible se cargan desde las tablas maestras de Room `tbl_marcas` y `tbl_combustibles`.
* **Endpoints REST API**:
  - `GET /api/vehicles/catalog` (Catálogo Maestro)
  - `GET /api/vehicles`
  - `POST /api/vehicles`
  - `PUT /api/vehicles/{id}`
  - `DELETE /api/vehicles/{id}`
* **JSON Esperado**:
```json
{
  "id": "VEH-606",
  "licensePlate": "CL-154920",
  "brand": "Toyota",
  "fuelType": "Diésel",
  "passengerCapacity": 5
}
```

---

### 27. Módulo: Lecturas de Agua (`WatCrudActivity` / `WatListActivity`)
* **ListActivity**: Historial de lecturas de medidores. Filtro por sector/provincia.
* **CrudActivity**: Toma de lecturas de consumo de agua.
* **Reglas de Negocio**:
  - Al iniciar la pantalla, consulta `GET /api/water-readings/catalog` para actualizar sectores y tarifas a Room.
  - `currentReading` debe ser estrictamente mayor o igual a `previousReading`.
  - El consumo en metros cúbicos se calcula como `consumption = currentReading - previousReading`.
  - El sector y la provincia se leen de `tbl_provincias` y `tbl_sectores_medidor` en Room.
  - El monto estimado a cobrar se calcula multiplicando `consumption * tarifaM3` (traído de la tabla `tbl_tarifa_m3` en Room).
* **Endpoints REST API**:
  - `GET /api/water-readings/catalog` (Catálogo Maestro)
  - `GET /api/water-readings`
  - `POST /api/water-readings`
  - `PUT /api/water-readings/{id}`
  - `DELETE /api/water-readings/{id}`
* **JSON Esperado**:
```json
{
  "id": "WAT-882",
  "meterNumber": "MED-00948",
  "province": "Alajuela",
  "sector": "Sector Norte - Alajuela",
  "previousReading": 1250,
  "currentReading": 1285,
  "consumptionM3": 35,
  "estimatedCost": 17500.00
}
```
