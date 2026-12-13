# Proyecto Android: Desarrollo de funcionalidades CRUD (Grupo 2)

## 1. Instrucciones generales

1. Cada estudiante debe desarrollar una funcionalidad específica del mismo proyecto, creando una pantalla **CRUD**.
2. Cada archivo agregado y su código deben estar escritos en **inglés**.
3. Todos los textos mostrados en pantalla deben estar en **inglés** y utilizar los recursos `string` existentes. No se permite *hardcodear* textos ni agregar nuevos `strings`.
4. Cada estudiante debe crear su propio **branch** a partir de `development`, realizar sus cambios, resolver conflictos y crear un **Pull Request** hacia `development`.
5. El título del PR debe seguir el formato **`NombrePersona-NombreEscenario`**, por ejemplo, `EverBarahona-Incidents`.
   - Describir lo implementado.
   - Adjuntar capturas de la aplicación funcionando en emulador o dispositivo y evidencias del debugging utilizado para encontrar errores.
   - Explicar los errores encontrados y sus soluciones.
   - Si identifica malas prácticas que requieran modificar archivos restringidos, describirlas y proponer los cambios necesarios **sin realizarlos**.
6. Respetar el prefijo asignado en Activities, clases y objetos XML (layouts, TextViews, Buttons, etc.).

## 2. Lineamientos técnicos

- No modificar `AndroidManifest.xml`, `MainActivity`, recursos `strings`, menú ni utilidades (`util`) del proyecto base.
- Se pueden crear clases nuevas relacionadas con el escenario y modificar las Activities y layouts correspondientes.
- No modificar `Person`, `Identifier`, `IRepository` ni `MemoryManager`.
- **No crear nuevos repositorios (`Repository`) ni nuevas implementaciones de `MemoryManager`.**
- Los `ViewModel` deben utilizar `MemoryManager`.
- Las entidades deben heredar de la clase abstracta `Identifier`.
- Si una mala práctica requiere modificar un archivo restringido, documentarla y explicar la solución sin modificarlo.

## 3. Rúbrica de evaluación

| Criterio | Detalle | Puntos |
|---|---|---:|
| Ejecución | El proyecto compila, se instala y se ejecuta en dispositivo o emulador. | 15 |
| Funcionalidad | CRUD (incluida detección de duplicados, actualización y borrado), menú, validaciones, integración y consistencia de datos. | 25 |
| Buenas prácticas | Herencia y orientación a objetos, evitar hardcoding, nombres de objetos y variables en inglés. | 10 |
| **Total** | | **50** |

## 4. Resumen de asignaciones

| N.º | Funcionalidad | Prefijo | Branch |
|---:|---|---|---|
| 1 | Citas médicas | `app_` | `vernon` |
| 2 | Control de vacunación | `vac_` | `justin` |
| 3 | Renovación de licencias | `lic_` | `Eliana` |
| 4 | Control de enfermería | `med_` | `luis-diaz` |
| 5 | Gestión de clientes | `cli_` | `minor` |
| 6 | Registro de vuelos | `fli_` | `julian` |
| 7 | Alquiler de vehículos | `rent_` | `jose` |
| 8 | Eventos culturales | `eve_` | `daniel` |
| 9 | Farmacia | `pha_` | `ariana` |
| 10 | Reclutamiento | `recru_` | `stacy` |
| 11 | Subastas | `bid_` | `derian` |
| 12 | SINPE Móvil | `sin_` | `josue` |
| 13 | Nómina | `pay_` | `clarence` |
| 14 | Inventario | `inv_` | `alison` |
| 15 | Naviera | `ship_` | `cristopher` |
| 16 | Biblioteca | `lib_` | `ana` |
| 17 | Tipo de cambio | `exch_` | `Angie` |
| 18 | Capacitación | `train_` | `siany` |
| 19 | Servicio de correo | `notif_` | `gerson` |
| 20 | Contribution Dashboard | `dash_` | `marcos` |
| 21 | Seguros médicos | `payen_` | `abdiel` |
| 22 | Campañas de marketing | `mark_` | `juan` |
| 23 | Pólizas empresariales | `ens_` | `wagner` |
| 24 | Autonomía de vehículos | `veh_` | *No asignado* |
| 25 | Órdenes de producción | `prod_` | *No asignado* |
| 26 | Calidad del agua | `wat_` | *No asignado* |

## 5. Descripción de funcionalidades

### 1. Citas médicas
**Prefijo:** `app_`  
**Branch:** `vernon`

- **Descripción:** Agendar citas de pacientes.
- **Datos:** Información y contacto del paciente, nombre del médico, especialidad, fecha y hora.
- **Interfaz:** Especialidades en lista desplegable de selección única.
- **Validación:** Fecha y hora de la cita posteriores al momento actual.

### 2. Control de vacunación
**Prefijo:** `vac_`  
**Branch:** `justin`

- **Descripción:** Registrar vacunas aplicadas durante una campaña.
- **Datos:** Paciente, tipo de vacuna, sede, fecha y hora.
- **Validación:** Fecha y hora de vacunación no posteriores al momento actual.

### 3. Renovación de licencias
**Prefijo:** `lic_`  
**Branch:** `Eliana`

- **Descripción:** Controlar licencias renovadas.
- **Datos:** Usuario, tipo de licencia, código de dictamen médico, puntaje actual, fecha y hora de renovación.
- **Validaciones:** Puntaje mayor a **65** y fecha y hora no posteriores al momento actual.

### 4. Control de enfermería
**Prefijo:** `med_`  
**Branch:** `luis-diaz`

- **Descripción:** Registrar pacientes atendidos por enfermería.
- **Datos:** Paciente, presión arterial, peso, altura, oxigenación, fecha y hora de atención.
- **Validación:** Formato correcto de presión arterial, por ejemplo `120/80`.

### 5. Gestión de clientes
**Prefijo:** `cli_`  
**Branch:** `minor`

- **Descripción:** Registrar clientes corporativos.
- **Datos:** Empresa, cédula jurídica, dirección (provincia, cantón y distrito) y servicios contratados.
- **Interfaz:** Multiselección de Internet empresarial, telefonía IP, hosting y soporte técnico.
- **Validaciones:** Cédula jurídica única y con formato oficial; al menos un servicio seleccionado.

### 6. Registro de vuelos
**Prefijo:** `fli_`  
**Branch:** `julian`

- **Descripción:** Registrar reservas de vuelos por persona.
- **Datos:** Datos personales, país de origen, país de destino, número de vuelo, fecha y hora.
- **Interfaz:** Listas de países de origen y destino.
- **Validaciones:** Número de vuelo alfanumérico estándar (ejemplo `AB1234`); fecha y hora futuras; origen distinto de destino.

### 7. Alquiler de vehículos
**Prefijo:** `rent_`  
**Branch:** `jose`

- **Descripción:** Registrar clientes que alquilan vehículos.
- **Datos:** Datos personales, tipo de vehículo, placa, kilometraje y licencia del conductor.
- **Interfaz:** Lista desplegable de tipos de vehículo: hatchback, sedán, todo terreno y microbús.

### 8. Eventos culturales
**Prefijo:** `eve_`  
**Branch:** `daniel`

- **Descripción:** Registrar estudiantes asistentes a eventos culturales.
- **Datos:** Información personal, institución, lugar, fecha y hora del evento, asiento y tipo de evento.
- **Interfaz:** Lista desplegable de Teatro, Cine y Concierto.
- **Validación:** No duplicar el mismo asiento para el mismo evento entre personas distintas.

### 9. Farmacia
**Prefijo:** `pha_`  
**Branch:** `ariana`

- **Descripción:** Registrar compras de medicamentos por pacientes.
- **Datos:** Paciente, medicamentos, monto total, fecha y hora de compra.
- **Interfaz:** Multiselección de crema, pastillas y jarabe.
- **Validación:** Fecha y hora de compra no posteriores al momento actual.

### 10. Reclutamiento
**Prefijo:** `recru_`  
**Branch:** `stacy`

- **Descripción:** Registrar postulaciones de personas en una feria de empleo.
- **Datos:** Persona, provincia, cantón, distrito, empresa, roles de interés, pretensión salarial, años de experiencia, fecha y hora.
- **Interfaz:** Multiselección de Software, Infraestructura, Redes, Seguridad y QA.
- **Validaciones:** No permitir dos registros de la misma persona para la misma empresa; fecha y hora no posteriores al momento actual.

### 11. Subastas
**Prefijo:** `bid_`  
**Branch:** `derian`

- **Descripción:** Registrar pujas por artículos.
- **Datos:** Persona, fecha y hora, monto, código y descripción del artículo, indicador de adjudicación.
- **Interfaz:** Lista de artículos con selección de uno.
- **Validaciones:** Monto mayor a la puja anterior; fecha y hora no posteriores al momento actual.

### 12. SINPE Móvil
**Prefijo:** `sin_`  
**Branch:** `josue`

- **Descripción:** Registrar transferencias SINPE Móvil.
- **Datos:** Persona de origen, teléfono y nombre del destinatario, monto, descripción, fecha y hora.
- **Validaciones:** Teléfono destino de exactamente 8 dígitos; origen y destino distintos; fecha y hora no posteriores al momento actual.

### 13. Nómina
**Prefijo:** `pay_`  
**Branch:** `clarence`

- **Descripción:** Registrar información para pagos de salarios.
- **Datos:** Empleado, número de empleado, puesto, salario, cuenta IBAN, mes de pago y banco.
- **Interfaz:** Lista de bancos con selección única.
- **Validaciones:** IBAN con formato oficial; mes válido y no posterior al actual.

### 14. Inventario
**Prefijo:** `inv_`  
**Branch:** `alison`

- **Descripción:** Registrar ingresos de productos al inventario.
- **Datos:** Persona responsable (ID, nombre y correo), código y nombre del producto, cantidad, fecha y hora, proveedor y costo unitario.
- **Interfaz:** Lista de proveedores para seleccionar uno.
- **Validación:** Fecha y hora de ingreso no posteriores al momento actual.

### 15. Naviera
**Prefijo:** `ship_`  
**Branch:** `cristopher`

- **Descripción:** Registrar mantenimiento de contenedores.
- **Datos:** Número de contenedor, persona responsable, fecha y hora, tipo (húmedo o seco), temperatura, peso y producto.
- **Interfaz:** Producto seleccionable.
- **Validaciones:** Número de contenedor único y alfanumérico; fecha y hora no posteriores al momento actual.

### 16. Biblioteca
**Prefijo:** `lib_`  
**Branch:** `ana`

- **Descripción:** Registrar reservas de libros.
- **Datos:** Estudiante, libros, fecha y hora de reserva, fecha de devolución y sede.
- **Interfaz:** Lista de libros con multiselección.
- **Validación:** Fecha de devolución posterior a la fecha de reserva.

### 17. Tipo de cambio
**Prefijo:** `exch_`  
**Branch:** `Angie`

- **Descripción:** Registrar cambios de dólares a colones o de colones a dólares.
- **Datos:** Persona, fecha y hora, valor del tipo de cambio, monto, dirección del cambio y entidad bancaria.
- **Interfaz:** Mostrar el monto a pagar calculado según el tipo de cambio y seleccionar banco de una lista.
- **Validación:** Fecha y hora no posteriores al momento actual.

### 18. Capacitación
**Prefijo:** `train_`  
**Branch:** `siany`

- **Descripción:** Registrar personas inscritas en cursos.
- **Datos:** Persona, cursos y fecha en que recibirá los cursos.
- **Interfaz:** Lista de cursos con multiselección.
- **Validación:** Fecha de capacitación no anterior a la fecha actual.

### 19. Servicio de correo
**Prefijo:** `notif_`  
**Branch:** `gerson`

- **Descripción:** Registrar notificaciones por correo electrónico.
- **Datos:** Remitente, mensaje, título, fecha de envío, CC, CCO y destinatarios.
- **Interfaz:** Lista de destinatarios con multiselección.
- **Validación:** Fecha de envío posterior al día actual.

### 20. Contribution Dashboard
**Prefijo:** `dash_`  
**Branch:** `marcos`

- **Descripción:** Registrar contribuciones mensuales por persona para un dashboard.
- **Datos:** Persona, total numérico de contribuciones, día, mes y año.
- **Validación:** No duplicar persona en el mismo mes y año; se permiten registros en meses o años diferentes.

### 21. Seguros médicos
**Prefijo:** `payen_`  
**Branch:** `abdiel`

- **Descripción:** Registrar solicitudes de reembolso; una persona puede presentar varias solicitudes.
- **Datos:** Persona (ID, nombre, correo), especialidad, fecha y hora de cita y solicitud, monto de cita, monto total de medicamentos y medicamentos recetados.
- **Interfaz:** Lista de medicamentos con multiselección; mostrar el 80 % del total reembolsable.
- **Cálculo:** `Reembolso = (MontoCita + MontoMedicamentos) * 0.80`.

### 22. Campañas de marketing
**Prefijo:** `mark_`  
**Branch:** `juan`

- **Descripción:** Registrar campañas de marketing.
- **Datos:** Código, nombre, presupuesto, fechas de inicio y fin, canal, responsable y provincia.
- **Interfaz:** Selección de canal (Digital, TV, Radio) y provincia de una lista.
- **Validaciones:** Presupuesto mayor a cero; canal permitido; fecha de inicio no posterior a la final.

### 23. Pólizas empresariales
**Prefijo:** `ens_`  
**Branch:** `wagner`

- **Descripción:** Registrar pólizas de seguro empresarial.
- **Datos:** Número de póliza, empresa, tipo de seguro, fechas de inicio y vencimiento, prima.
- **Interfaz:** Seleccionar empresa y tipo de seguro de listas.
- **Validaciones:** Número de póliza único; vencimiento posterior al inicio.

### 24. Autonomía de vehículos
**Prefijo:** `veh_`  
**Branch:** *No asignado*

- **Descripción:** Registrar autonomía estimada tras cada carga completa.
- **Datos:** ID vehículo, fecha de carga, autonomía (km), porcentaje inicial y final de batería, marca, propietario y tipo de vehículo.
- **Interfaz:** Seleccionar marca y tipo (sedán, carga, SUV, van) de listas.
- **Validaciones:** Autonomía mayor a 0 km; porcentaje final no superior a 100 %.

### 25. Órdenes de producción
**Prefijo:** `prod_`  
**Branch:** *No asignado*

- **Descripción:** Registrar órdenes de producción.
- **Datos:** Número de orden, productos, cantidad, fechas de inicio y entrega, empresa destinataria.
- **Interfaz:** Productos con multiselección y empresa desde una lista; misma cantidad para todos los productos seleccionados.
- **Validaciones:** Cantidad mayor a cero; entrega posterior al inicio.

### 26. Calidad del agua
**Prefijo:** `wat_`  
**Branch:** *No asignado*

- **Descripción:** Registrar mediciones de calidad del agua.
- **Datos:** ID NIS, fecha, nivel de pH, turbidez, contaminantes detectados y datos del propietario.
- **Interfaz:** Lista de contaminantes con multiselección.
- **Validaciones:** pH entre 0 y 14; turbidez no negativa; fecha no posterior a la actual.

## 6. Lista de verificación de entrega

### Implementación
- [ ] CRUD completo: crear, consultar, actualizar y eliminar.
- [ ] Validaciones y control de duplicados según el escenario.
- [ ] Controles de selección requeridos.
- [ ] Prefijos y nombres en inglés.
- [ ] Sin textos hardcoded ni nuevos recursos `string`.
- [ ] `ViewModel` utiliza `MemoryManager`.
- [ ] Entidades heredan de `Identifier`.
- [ ] No se modificaron archivos restringidos.
- [ ] No se crearon nuevos repositorios ni clases `MemoryManager`.

### Control de versiones
- [ ] Branch creado desde `development`.
- [ ] Cambios confirmados en commits.
- [ ] Conflictos resueltos.
- [ ] PR hacia `development` con título requerido.

### Evidencias
- [ ] Capturas de la aplicación funcionando en emulador o dispositivo.
- [ ] Evidencias de debugging.
- [ ] Explicación de errores y soluciones.
- [ ] Documentación de malas prácticas que requieren cambios restringidos, si aplica.

> **Nota:** Las funcionalidades 24, 25 y 26 no tienen branch asignado en el texto proporcionado para el grupo 2.
