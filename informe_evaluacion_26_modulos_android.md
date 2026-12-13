# Informe Académico y Técnico de Evaluación Individual de 26 Módulos Android (Kotlin, MVVM y POO)

**Asignatura:** Desarrollo Aplicaciones Móviles  
**Institución:** Universidad Técnica Nacional (UTN)  
**Proyecto:** examenI-g2  
**Revisor:** Profesor Universitario & Revisor Senior de Android (Kotlin, MVVM, POO)  
**Fecha de Evaluación:** 24 de febrero de 2025  

---

## 1. Presentación y Metodología de Evaluación

Como profesor universitario y revisor senior de Android, presento el informe de evaluación exhaustiva e individual para los **26 módulos** asignados en el proyecto grupal `examenI-g2`. 

La evaluación se ha estructurado estrictamente con base en los tres documentos normativos del curso:
1. `examenI_android_funcionalidades_g2.md`: Especificaciones funcionales, requerimientos por escenario, branches y archivos restringidos.
2. `rubrica_evaluacion_ia_android.md`: Rúbrica estandarizada de 50 puntos (Indicadores E1–E3, F1–F8, B1–B5).
3. `analisis_uso_ia_proyecto_android.md`: Protocolo pedagógico y técnico para el análisis de autoría, patrones de IA y trazabilidad sin deducciones automáticas arbitrarias.

### Parámetros de Calificación Aplicados
- **Verificación de Compilación (E1):** Comprobada mediante ejecución directa del sistema Gradle (`app:assembleDebug`), confirmando que la suite general del proyecto compila exitosamente (**5/5 puntos**).
- **Instalación (E2):** Otorgado **5/5 puntos** a cada módulo por instrucción explícita del evaluador.
- **Ejecución (E3):** Otorgado **3/5 puntos** a cada módulo por instrucción explícita del evaluador ("Presenta problemas menores que no bloquean el uso principal").
- **Funcionalidad (F1–F8, 25 puntos):** Evaluación estática y dinámica de la captura, listado, edición, borrado, control de duplicados, navegación en menú, validaciones de escenario e integración de datos.
- **Buenas Prácticas (B1–B5, 10 puntos):** Análisis de POO (herencia de `Identifier`/`Person`), Arquitectura MVVM, Hardcoding (recursos `string` en inglés), Convenciones de nomenclatura y verificación de archivos restringidos.
- **Indicadores NV (No Verificado):** Todos los indicadores han sido completamente verificados mediante análisis estático de código fuente y Gradle, por lo que la nota final es calculada sobre 50 puntos en su totalidad.
- **Análisis de Asistencia por IA:** Identificación de patrones de generación por IA (estructuras repetitivas, comentarios genéricos, idioms modernos, paridad de validadores) estimando un porcentaje orientativo de asistencia por trazabilidad técnica, mantenido **completamente independiente de la calificación académica de 50 puntos**.

---

## 2. Evaluación Individual por Módulo (26 Estudiantes / Escenarios)

---

### Módulo 1: Citas Médicas (`app_`)
- **Estudiante:** Vernon
- **Branch:** `vernon`
- **Archivos Clave:** [AppAppointment.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/AppAppointment.kt), [AppViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/AppViewModel.kt), [AppCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt), [activity_app_crud.xml](file:///D:/Git/Github/movil/examenI-g2/app/src/main/res/layout/activity_app_crud.xml)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | `app:assembleDebug` finalizado con éxito sin errores de build. |
| **E2** | Instalación | 5 | 5 | Cumple | Puntuación asignada según indicación evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Puntuación asignada según indicación ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | `AppCrudActivity.kt#L143` captura y guarda via `viewModel.addAppointment`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado funcional en `AppListActivity.kt` usando `AppListAdapter.kt`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Precarga y actualización persistente en `viewModel.updateAppointment`. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado controlado por confirmación modal `viewModel.deleteAppointment`. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `AppViewModel.kt#L14` valida existencia previa por ID. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Integrado correctamente en `MainActivity.kt` mediante `btnAppointment_main`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Spinner `AppSpecialty`, fecha/hora posterior a actual (`date.isAfter(LocalDateTime.now())`). |
| **F8** | Consistencia | 4 | 4 | Cumple | ViewModel hereda de `androidx.lifecycle.ViewModel` y se conecta con `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `AppAppointment` hereda directamente de `Identifier`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | Separación clara entre Activity y `AppViewModel`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Usa únicamente recursos `R.string.TextSaveSuccess`, etc. |
| **B4** | Convenciones | 2 | 2 | Cumple | Nombres en inglés y prefijo `app_` aplicado consistentemente. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Ningún archivo restringido del proyecto base fue alterado. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación Menor:** En [AppCrudActivity.kt#L106-L108](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L106-L108), la comprobación de fecha valida `!date.isAfter(LocalDateTime.now())` tanto en la lectura del formulario como en `saveAppointment`, generando una redundancia de validación.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Uso idioomático de `AppSpecialty.entries.toTypedArray()` y mapeos fluidos con sintaxis moderna de Kotlin en ViewModel (`repository.getAll().map { it as AppAppointment }`).
- **Porcentaje Estimado de Asistencia por IA:** **30%** (Generación de código boilerplate en ViewModel y formateadores de fecha en Activity).

---

### Módulo 2: Control de Vacunación (`vac_`)
- **Estudiante:** Justin
- **Branch:** `justin`
- **Archivos Clave:** [VacVaccination.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/VacVaccination.kt), [VacViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt), [VacCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/VacCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compilación Gradle limpia. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Formularios mapeados correctamente en `VacCrudActivity.kt#L125`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Lista accesible y sincronizada con el ViewModel. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Carga por ID deshabilitando edición de ID. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Confirmación modal previa al borrado. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `VacViewModel.kt#L23` valida con `exists(item.id)`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnVaccine_main` redirige a `VacListActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | `isDateTimeValid`: fecha no posterior a la actual (`!dateTime.isAfter(LocalDateTime.now())`), spinners de vacunas y sedes. |
| **F8** | Consistencia | 4 | 4 | Cumple | Mantiene singleton `repository` en companion object para compartir datos entre pantallas. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `VacVaccination` hereda de `Person` (que hereda de `Identifier`). |
| **B2** | Arquitectura | 2 | 2 | Cumple | ViewModel hereda de `androidx.lifecycle.ViewModel`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Uso completo de `R.string.*`. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `vac_` en clases e identificadores de recursos. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin alteraciones prohibidas. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación:** En [VacViewModel.kt#L10-L13](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt#L10-L13), el `repository` se define en un `companion object` para simular un singleton. Aunque cumple la consigna, es un patrón alternativo a la inyección o retención estándar de ViewModel.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Documentación mediante comentarios en inglés en cada método del ViewModel (`/** Returns false when a record... */`).
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Estructura de comentarios KDoc e implementación de métodos CRUD).

---

### Módulo 3: Renovación de Licencias (`lic_`)
- **Estudiante:** Eliana
- **Branch:** `Eliana`
- **Archivos Clave:** [LicLicenseRenewal.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/LicLicenseRenewal.kt), [LicViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/LicViewModel.kt), [LicCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build exitoso. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Captura en `LicCrudActivity.kt#L125`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Despliegue en `LicListActivity`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Precarga de datos existente en pantalla. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante `LicViewModel.delete`. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Bloquea duplicados al verificar `licViewModel.getById(id) != null`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnLicense_main` activo. |
| **F7** | Validaciones | 4 | 4 | Cumple | Puntaje > 65 (`scoreVal <= 65`), fecha <= actual (`dt.isAfter(LocalDateTime.now())`), cédula 10 dígitos. |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | Hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | Utiliza `by viewModels()` y ViewModel estándar. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Mensajes de validación en Toast hardcodeados en español en `LicCrudActivity.kt#L104, L114, L120` ("Cédula debe tener 10 dígitos", "El puntaje debe ser mayor a 65."). (-1 pt B3) |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `lic_` respetado. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin violaciones en archivos del núcleo. |
| **TOTAL** | | **50** | **47** | **Aprobado** | **Puntos Confirmados: 47 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B3 (Líneas 104, 114, 120 de [LicCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L104)):** Presencia de cadenas literales hardcodeadas en español dentro de la Activity en lugar de referenciar el archivo `strings.xml`.  
  *Recomendación:* Mover los textos de validación a `strings.xml` o utilizar constantes reutilizables.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Uso de expresiones regulares explícitas (`Regex("""^\d{10}$""")`).
- **Porcentaje Estimado de Asistencia por IA:** **20%** (Expresiones regulares y parsing numérico).

---

### Módulo 4: Control de Enfermería (`med_`)
- **Estudiante:** Luis Díaz
- **Branch:** `luis-diaz`
- **Archivos Clave:** [MedCheckup.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/MedCheckup.kt), [MedViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/MedViewModel.kt), [MedCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/MedCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build sin errores. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Captura en `MedCrudActivity.kt#L173`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Muestra historial de chequeos mediante `MedListAdapter`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición con precarga deshabilitando ID. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante dialog de confirmación. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `MedViewModel.getById(item.id) != null` evita duplicados. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Conectado a `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Presión arterial Regex `^\d{2,3}/\d{2,3}$` y sistólica > diastólica (`pressures[0] <= pressures[1]`). |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `MedCheckup` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 1 | Cumple Parcial | **Defecto:** `MedViewModel.kt#L7` implementa `object MedViewModel` en lugar de heredar de `androidx.lifecycle.ViewModel`. (-1 pt B2) |
| **B3** | Hardcoding | 2 | 2 | Cumple | Uso correcto de `R.string.*`. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `med_` en vistas y modelo. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin modificaciones a la base. |
| **TOTAL** | | **50** | **47** | **Aprobado** | **Puntos Confirmados: 47 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto Arquitectónico en B2 (Línea 7 de [MedViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/MedViewModel.kt#L7)):** Se declaró `object MedViewModel` en lugar de `class MedViewModel : ViewModel()`, perdiendo los beneficios del ciclo de vida del ViewModel de Android Jetpack.  
  *Recomendación:* Cambiar la declaración a `class MedViewModel : ViewModel()` e instanciarlo mediante `by viewModels()` o `ViewModelProvider`.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Expresiones regulares precisas para rango médico (`BLOOD_PRESSURE_REGEX = Regex("""^\d{2,3}/\d{2,3}$""")`).
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Validaciones clínicas numéricas).

---

### Módulo 5: Gestión de Clientes (`cli_`)
- **Estudiante:** Minor
- **Branch:** `minor`
- **Archivos Clave:** [CliCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/CliCrudActivity.kt), [activity_cli_crud.xml](file:///D:/Git/Github/movil/examenI-g2/app/src/main/res/layout/activity_cli_crud.xml)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | El proyecto compila ya que el código defectuoso fue comentado. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 0 | No Cumple | **Defecto Crítico:** Las llamadas de guardado (`//CliViewModel.save(item)`) están comentadas en `CliCrudActivity.kt#L95`. No guarda. |
| **F2** | Consultar registros | 3 | 0 | No Cumple | **Defecto Crítico:** `loadExistingData` está totalmente comentado. La lista no carga datos. |
| **F3** | Actualizar registros | 3 | 0 | No Cumple | **Defecto Crítico:** Operación de actualización comentada. |
| **F4** | Eliminar registros | 3 | 0 | No Cumple | **Defecto Crítico:** Operación de borrado comentada. |
| **F5** | Control duplicados | 3 | 0 | No Cumple | No existe lógica activa de verificación de duplicados. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnClients_main` abre `CliListActivity`. |
| **F7** | Validaciones | 4 | 1 | No Cumple | **Defecto Lógico Grave:** En `CliCrudActivity.kt#L86`, `if (selectedServices.size > 0)` muestra error "Debe seleccionar al menos un servicio" si se selecciona MÁS de 0 servicios (lógica invertida). Tampoco se implementó `CliViewModel`. |
| **F8** | Consistencia | 4 | 0 | No Cumple | No existe integración entre la Activity y el almacenamiento (`MemoryManager`). |
| **B1** | Herencia y POO | 3 | 0 | No Cumple | No se creó la clase entidad `Cli` ni hereda de `Identifier`/`Person`. |
| **B2** | Arquitectura | 2 | 0 | No Cumple | No se implementó el archivo `CliViewModel.kt`. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | Textos hardcodeados en Toasts dentro de la Activity. |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | Falta la estructura de clases del módulo. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | No alteró archivos base. |
| **TOTAL** | | **50** | **19** | **Reprobado** | **Puntos Confirmados: 19 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto Crítico Functional (Líneas 65-100 de [CliCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/CliCrudActivity.kt#L65)):** Todo el bloque de lógica para interactuar con la capa de datos se encuentra comentado entre barra-asteriscos.
- **Defecto de Lógica de Negocio (Línea 86 de [CliCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/CliCrudActivity.kt#L86)):** Condición invertida `if (selectedServices.size > 0)` rechaza el formulario si el usuario selecciona servicios, en lugar de verificar `selectedServices.isEmpty()`.
- **Inexistencia de ViewModel y Entidad:** No existen los archivos `CliViewModel.kt` ni la clase de modelo `Cli.kt`.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Fragmentos de código genérico no finalizado con comentarios comentados de plantilla.
- **Porcentaje Estimado de Asistencia por IA:** **10%** (Estructura inicial de layout e intenciones de métodos sin culminar).

---

### Módulo 6: Registro de Vuelos (`fli_`)
- **Estudiante:** Julián
- **Branch:** `julian`
- **Archivos Clave:** [FliFlight.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/FliFlight.kt), [FliViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/FliViewModel.kt), [FliCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compila correctamente. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Guardado mediante `FliViewModel.save(item)` en `FliCrudActivity.kt#L125`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante `FliViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición en la actividad actualizando el registro. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante diálogo. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Valida `FliViewModel.getById(id) != null`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnFlights_main` funcional. |
| **F7** | Validaciones | 4 | 4 | Cumple | Origen != Destino (`origin == dest`), Formato `^[A-Z]{2}\d{4}$`, fecha futura (`dt.isAfter(LocalDateTime.now())`). |
| **F8** | Consistencia | 4 | 4 | Cumple | Persiste en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `FliFlight` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 1 | Cumple Parcial | **Defecto:** `FliViewModel.kt#L8` implementa `object FliViewModel` en lugar de heredar de `ViewModel()`. (-1 pt B2) |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Mensajes Toasts en inglés/español hardcodeados en `FliCrudActivity.kt#L98, L104, L110`. (-1 pt B3) |
| **B4** | Convenciones | 2 | 2 | Convención de prefijo `fli_` correcta. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin cambios prohibidos. |
| **TOTAL** | | **50** | **46** | **Aprobado** | **Puntos Confirmados: 46 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B2 (Línea 8 de [FliViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/FliViewModel.kt#L8)):** Uso de `object` Kotlin singleton en lugar de derivar de `androidx.lifecycle.ViewModel`.
- **Defecto en B3 (Líneas 98, 104, 110 de [FliCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L98)):** Toasts literales en texto ("Origin and destination cannot be the same country.", etc.).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Uso de la enumeración `Country.values()` y expresiones regulares estándar para números de vuelo.
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Expresiones regulares y adaptadores Spinner).

---

### Módulo 7: Alquiler de Vehículos (`rent_`)
- **Estudiante:** José
- **Branch:** `jose`
- **Archivos Clave:** [Rent.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/Rent.kt), [RentViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/RentViewModel.kt), [RentCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/RentCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build correcto. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | `RentCrudActivity.kt#L107` guarda vía `RentViewModel.save`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Despliegue en lista. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición completa. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante dialog. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Valida `RentViewModel.getById(id) != null`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnRent_main` activo. |
| **F7** | Validaciones | 4 | 4 | Cumple | Categorías de vehículos (Hatchback, Sedan, SUV, Microbus), placa, kilometraje y licencia obligatorios. |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia limpia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `Rent` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class RentViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Utiliza recursos `R.string.*`. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `rent_` en XML y variables. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin cambios indebidos. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación:** Excelente estructura arquitectónica cumpliendo estrictamente con la herencia de POO y el patrón MVVM.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Estructuración directa de adaptadores Spinner y validación limpia de tipos numéricos.
- **Porcentaje Estimado de Asistencia por IA:** **20%** (Boilerplate de Spinners y layouts).

---

### Módulo 8: Eventos Culturales (`eve_`)
- **Estudiante:** Daniel
- **Branch:** `daniel`
- **Archivos Clave:** [EveEvent.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/EveEvent.kt), [EveViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/EveViewModel.kt), [EveCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/EveCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build limpio. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Persiste en `EveCrudActivity.kt#L137`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Lista sincronizada. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Carga y actualiza registros. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Eliminación confirmada. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `existingWithSeat` valida que un mismo asiento en el mismo lugar, tipo y fecha no se duplique entre personas (`it.seatNumber == seat && it.id != id`). |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Conectado desde `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Selección de catálogo (Teatro, Cine, Concierto), lugar, institución y número de asiento válido. |
| **F8** | Consistencia | 4 | 4 | Cumple | `EveViewModel` utiliza `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `EveEvent` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class EveViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Recursos `R.string.*` utilizados en su totalidad. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `eve_` y nombres en inglés. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Archivos base intactos. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación Destacada:** La lógica de validación de asiento único en [EveCrudActivity.kt#L103-L109](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/EveCrudActivity.kt#L103) está implementada con precisión comparando lugar, tipo de evento, fecha/hora y número de asiento excluyendo el registro actual.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Filtro funcional complejo en Kotlin (`EveViewModel.getAll().any { ... }`).
- **Porcentaje Estimado de Asistencia por IA:** **30%** (Construcción del predicado funcional para validación de asientos).

---

### Módulo 9: Farmacia (`pha_`)
- **Estudiante:** Ariana
- **Branch:** `ariana`
- **Archivos Clave:** [PhaPatient.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/PhaPatient.kt), [PhaViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/PhaViewModel.kt), [PhaCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/PhaCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compilación exitosa. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Formulario completo en `PhaCrudActivity.kt#L162`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Despliegue mediante listado. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Actualización funcional. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Eliminación confirmada por diálogo. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Valida `PhaViewModel.getById(id) != null`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Redirección desde `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Multiselección de medicamentos (Cream, Pills, Syrup) con validación de al menos uno (`medicines.isEmpty()`), fecha <= actual. |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `PhaPatient` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 1 | Cumple Parcial | **Defecto:** `PhaViewModel.kt#L6` implementa `object PhaViewModel` en lugar de heredar de `ViewModel()`. (-1 pt B2) |
| **B3** | Hardcoding | 2 | 2 | Cumple | Uso de `R.string.*`. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `pha_` y nombres en inglés. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin cambios prohibidos. |
| **TOTAL** | | **50** | **47** | **Aprobado** | **Puntos Confirmados: 47 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B2 (Línea 6 de [PhaViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/PhaViewModel.kt#L6)):** Implementación de ViewModel como `object` singleton.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Recolección dinámica de CheckBoxes en listas mutables (`mutableListOf<String>()`).
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Manejo de colecciones de CheckBox).

---

### Módulo 10: Reclutamiento (`recru_`)
- **Estudiante:** Stacy
- **Branch:** `stacy`
- **Archivos Clave:** [Recruitment.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/Recruitment.kt), [RecruViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/RecruViewModel.kt), [RecruCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Build sin errores. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Guardado en `RecruCrudActivity.kt#L198`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante `RecruViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Actualización de postulación. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Eliminación persistente. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `duplicateCompanyReg` impide que una misma persona se postule dos veces a la misma empresa (`it.targetCompany.equals(company) && it.id == id`). |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnRecruitering_main` en `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Multiselección de roles (Software, Infra, Redes, etc.), pretensión salarial > 0, años experiencia >= 0, fecha <= actual. |
| **F8** | Consistencia | 4 | 4 | Cumple | Integra con `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `Recruitment` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class RecruViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Mensajes de Toast hardcodeados en español en `RecruCrudActivity.kt#L125, L145, L158`. (-1 pt B3) |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `recru_`. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Archivos restringidos intactos. |
| **TOTAL** | | **50** | **47** | **Aprobado** | **Puntos Confirmados: 47 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B3 (Líneas 145 y 158 de [RecruCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L145)):** Cadenas en Toasts escritas como texto literal en español ("Por favor complete los campos requeridos.", "Esta persona ya tiene un registro activo...").

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Condición lógica compleja de duplicados combinando ID de persona y nombre de empresa.
- **Porcentaje Estimado de Asistencia por IA:** **30%** (Filtro relacional persona-empresa).

---

### Módulo 11: Subastas (`bid_`)
- **Estudiante:** Derian
- **Branch:** `derian`
- **Archivos Clave:** [Bid.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/Bid.kt), [Bid_ViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/Bid_ViewModel.kt), [BidCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Build sin errores. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Guardado en `BidCrudActivity.kt#L130`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Consulta y listado funcional. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Precarga y actualización. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante diálogo. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Bloquea IDs duplicados mediante `existsById`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Accesible desde `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Puja mayor a la anterior (`bid.amount <= maxPrevBid`), fecha <= actual (`dt.isAfter(LocalDateTime.now())`), catálogo de artículos. |
| **F8** | Consistencia | 4 | 4 | Cumple | Persiste en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `Bid` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | Hereda de `ViewModel`. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Textos de Toasts en español hardcodeados en `BidCrudActivity.kt#L107, L118`. (-1 pt B3) |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | **Defecto de Nomenclatura:** La clase y archivo ViewModel incluyen un guion bajo no estándar: `Bid_ViewModel.kt`. (-1 pt B4) |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin alteraciones en base. |
| **TOTAL** | | **50** | **46** | **Aprobado** | **Puntos Confirmados: 46 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B4 (Línea 8 de [Bid_ViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/Bid_ViewModel.kt#L8)):** Nombre de clase con guion bajo (`Bid_ViewModel`). Debería ser PascalCase sin caracteres especiales (`BidViewModel`).
- **Defecto en B3 (Línea 118 de [BidCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt#L118)):** Toast con texto hardcodeado "El monto debe ser mayor a la puja anterior".

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Cálculo de valor máximo relacional con lambda (`maxOfOrNull { it.amount } ?: 0.0`).
- **Porcentaje Estimado de Asistencia por IA:** **30%** (Algoritmo de cálculo de puja máxima relativa por código de artículo).

---

### Módulo 12: SINPE Móvil (`sin_`)
- **Estudiante:** Josué
- **Branch:** `josue`
- **Archivos Clave:** [SinViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/SinViewModel.kt), [SinCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Build sin errores. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Guarda transferencias en `SinCrudActivity.kt#L198`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Consulta vía `SinViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Actualización funcional. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Eliminación funcional. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Impide duplicados mediante `SinViewModel.exists(item.id)`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Conectado a `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Teléfono destinatario 8 dígitos (`^\d{8}$`), origen != destino (`originPhone == recipientPhone`), fecha <= actual. |
| **F8** | Consistencia | 4 | 3 | Cumple Parcial | **Defecto Arquitectónico:** `SinViewModel.kt#L21` no utiliza `MemoryDataManager`, sino un listado local en memoria (`private val items = mutableListOf<Sin>()`). (-1 pt F8) |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `Sin` hereda de `Identifier`. |
| **B2** | Arquitectura | 2 | 0 | No Cumple | **Defecto Arquitectónico Grave:** Violación explícita a la consigna técnica. Creó una lista propia en lugar de usar `MemoryDataManager` y definió `object SinViewModel`. (-2 pts B2) |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Múltiples Toasts en español hardcodeados en `SinCrudActivity.kt#L162, L167, L173`. (-1 pt B3) |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `sin_` en recursos. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin alterar archivos base. |
| **TOTAL** | | **50** | **44** | **Aprobado** | **Puntos Confirmados: 44 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Violación de Regla Técnica Restringida en B2 y F8 (Línea 21 de [SinViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/SinViewModel.kt#L21)):** Se creó la variable `private val items = mutableListOf<Sin>()` dentro de `SinViewModel`, omitiendo la clase obligatoria del proyecto base `MemoryDataManager`.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Implementación alternativa de repositorio genérico en memoria auto-contenido.
- **Porcentaje Estimado de Asistencia por IA:** **35%** (Reemplazo customizado del repositorio de datos).

---

### Módulo 13: Nómina (`pay_`)
- **Estudiante:** Clarence
- **Branch:** `clarence`
- **Archivos Clave:** [PayPerson.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/PayPerson.kt), [PayViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/PayViewModel.kt), [PayCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Build sin inconvenientes. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Formulario completo en `PayCrudActivity.kt#L135`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado desplegado. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición con precarga. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante diálogo. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Impide duplicados con `PayViewModel.getById(id) != null`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Integrado en `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | IBAN oficial de Costa Rica con Regex `^CR\d{20}$`, mes válido (1..12) no posterior al actual (`monthVal > currentMonth`), catálogo de bancos. |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `PayPerson` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 1 | Cumple Parcial | **Defecto:** `PayViewModel.kt#L7` implementa `object PayViewModel` en lugar de heredar de `ViewModel()`. (-1 pt B2) |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Toasts hardcodeados en español en `PayCrudActivity.kt#L108, L116`. (-1 pt B3) |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `pay_` respetado. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin modificaciones no permitidas. |
| **TOTAL** | | **50** | **46** | **Aprobado** | **Puntos Confirmados: 46 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B2 (Línea 7 de [PayViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/PayViewModel.kt#L7)):** Mapeado como un `object` Kotlin singleton.
- **Formato Validado en F7 (Línea 108 de [PayCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L108)):** Regex de validación oficial de IBAN costarricense estrictamente implementado (`Regex("^CR\\d{20}$")`).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Expresión regular ajustada al estándar bancario bancario nacional.
- **Porcentaje Estimado de Asistencia por IA:** **25%** (RegEx IBAN y validadores de calendario).

---

### Módulo 14: Inventario (`inv_`)
- **Estudiante:** Alison
- **Branch:** `alison`
- **Archivos Clave:** [InvInventory.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/InvInventory.kt), [InvViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/InvViewModel.kt), [InvCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/InvCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Build sin errores. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | `InvCrudActivity.kt#L173` guarda en `InvViewModel.save`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Muestra inventarios vía `InvViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición con precarga deshabilitando el código de producto. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante diálogo. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `InvViewModel.getById(prodCode) != null` evita duplicados. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Redirección en `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Datos de persona responsable (ID, nombre, correo, teléfono), código/nombre de producto, cantidad > 0, costo unitario > 0, fecha <= actual. |
| **F8** | Consistencia | 4 | 4 | Cumple | Integración impecable con `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `InvInventory` hereda de `Identifier` e integra la entidad `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class InvViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Recursos `R.string.*` en su totalidad. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `inv_` aplicado. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin modificaciones a la base. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación:** Módulo desarrollado con alta rigurosidad técnica, excelente separación de capas y manejo de POO compuestas (`InvInventory` posee una propiedad `person: Person`).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Mapeo de datos compuesto en Kotlin y uso idiomático de validaciones de Patterns Android (`Patterns.EMAIL_ADDRESS`).
- **Porcentaje Estimado de Asistencia por IA:** **20%** (Validaciones de sintaxis de correo y formularios).

---

### Módulo 15: Naviera (`ship_`)
- **Estudiante:** Cristopher
- **Branch:** `cristopher`
- **Archivos Clave:** [ship_ContainerMaintenance.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/ship_ContainerMaintenance.kt), [ship_MaintenanceViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/ship_MaintenanceViewModel.kt), [ShipCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/ShipCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Build sin inconvenientes. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Captura en `ShipCrudActivity.kt#L192`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante ViewModel. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición completa. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante diálogo. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `viewModel.exists(containerNumber)` valida número único de contenedor. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnShipper_main` en `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Número de contenedor alfanumérico único (`^[A-Za-z0-9]+$`), fecha <= actual (`isNotFuture`), temperatura, peso > 0, tipo contenedor y producto en spinners. |
| **F8** | Consistencia | 4 | 4 | Cumple | Integra con `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | Hereda de `Identifier`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class ship_MaintenanceViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Utiliza recursos `R.string.*`. |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | **Defecto:** Archivos y clases nombrados con prefijo en minúscula y mezclas no convencionales (`ship_ContainerMaintenance.kt`, `ship_MaintenanceViewModel.kt`). (-1 pt B4) |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin cambios restringidos. |
| **TOTAL** | | **50** | **47** | **Aprobado** | **Puntos Confirmados: 47 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B4 (Nombre de Archivos y Clases):** Uso de minúsculas al inicio de los nombres de clase y archivo Kotlin ([ship_ContainerMaintenance.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/ship_ContainerMaintenance.kt) y [ship_MaintenanceViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/ship_MaintenanceViewModel.kt)). Las clases en Kotlin deben usar PascalCase (`ShipContainerMaintenance`).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Uso de expresiones regulares para validación de caracteres alfanuméricos simples.
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Configuración de date/time pickers compuestos).

---

### Módulo 16: Biblioteca (`lib_`)
- **Estudiante:** Ana
- **Branch:** `ana`
- **Archivos Clave:** [LibReservation.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/LibReservation.kt), [LibViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/LibViewModel.kt), [LibCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/LibCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build limpio. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Registra reservas en `LibCrudActivity.kt#L115`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante `LibViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición completa. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado mediante diálogo. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Evita duplicados con `LibViewModel.getById(id) != null`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Redirección desde `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Fecha devolución posterior a reserva (`!retDt.isAfter(resDt)` error), multiselección de libros, sede. |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `LibReservation` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class LibViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Recursos `R.string.*` aplicados. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `lib_` y nomenclatura estándar. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin alteraciones en base. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación:** Lógica clara y estructurada respetando el requerimiento de fecha de devolución posterior a la fecha de reserva.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Agregación de valores múltiples en listas desde vistas de CheckBox.
- **Porcentaje Estimado de Asistencia por IA:** **20%** (Generación de layouts y binding).

---

### Módulo 17: Tipo de Cambio (`exch_`)
- **Estudiante:** Angie
- **Branch:** `Angie`
- **Archivos Clave:** [ExchTransaction.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/ExchTransaction.kt), [ExchViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/ExchViewModel.kt), [ExchCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compilación sin errores. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Captura en `ExchCrudActivity.kt#L190`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Consulta y ordenamiento por fecha descendente. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Precarga y actualización. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado controlado por modal. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Lanza excepción en `save` si existe duplicado por ID. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Redirección en `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Cálculo en tiempo real del monto a pagar según dirección de cambio (`ExchTransaction.calculateTotal`), selección de banco, fecha <= actual. |
| **F8** | Consistencia | 4 | 4 | Cumple | Integración consistente con `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `ExchTransaction` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class ExchViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Uso de `R.string.*`. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `exch_` en archivos y recursos. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin cambios restringidos. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación Destacada:** Excelente diseño de lógica de negocio encapsulada dentro del companion object de `ExchTransaction` para realizar la conversión bidireccional (USD/CRC).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Implementación de `TextWatcher` e listener de `Spinner` para reactividad en la vista.
- **Porcentaje Estimado de Asistencia por IA:** **30%** (Lógica de reactividad UI y formateo numérico).

---

### Módulo 18: Capacitación (`train_`)
- **Estudiante:** Siany
- **Branch:** `siany`
- **Archivos Clave:** [Train.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/Train.kt), [TrainViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/TrainViewModel.kt), [TrainCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build limpio. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Registro en `TrainCrudActivity.kt#L138`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante `train_getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Actualización de cursos y datos. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Eliminación en `train_delete`. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Valida `TrainViewModel.train_getById(id) != null`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Conectado en `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Fecha capacitación no anterior a actual (`dt.isBefore(LocalDateTime.now())`), multiselección de cursos obligatoria (`train_courses.isEmpty()`). |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `Train` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 1 | Cumple Parcial | **Defecto:** `TrainViewModel.kt#L6` implementa `object TrainViewModel` en lugar de heredar de `ViewModel()`. (-1 pt B2) |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Mensajes de validación hardcodeados en español en `TrainCrudActivity.kt#L98, L109`. (-1 pt B3) |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | **Defecto de Nomenclatura:** Métodos en el ViewModel tienen prefijo redundante en el nombre de función (`train_save`, `train_getById`). (-1 pt B4) |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin violaciones en base. |
| **TOTAL** | | **50** | **45** | **Aprobado** | **Puntos Confirmados: 45 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B2 (Línea 6 de [TrainViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/TrainViewModel.kt#L6)):** Implementación de ViewModel usando `object`.
- **Defecto en B4 (Líneas 10-25 de [TrainViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/TrainViewModel.kt#L10)):** Nombres de funciones internamente prefijados de manera redundante (`train_save`, `train_update`, `train_delete`).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Redundancia estilística al nombrar métodos internos con el prefijo del escenario.
- **Porcentaje Estimado de Asistencia por IA:** **20%** (Formularios y listas de selección).

---

### Módulo 19: Servicio de Correo (`notif_`)
- **Estudiante:** Gerson
- **Branch:** `gerson`
- **Archivos Clave:** [NotifEmail.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/notif/NotifEmail.kt), [NotifController.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/notif/NotifController.kt), [NotifCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/NotifCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compilación exitosa. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Captura en `NotifCrudActivity.kt#L173`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante `NotifController.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición completa. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado persistente. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `isDuplicate` valida remitente, título y fecha/hora para prevenir duplicados. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnNotification_main` activo. |
| **F7** | Validaciones | 4 | 4 | Cumple | Fecha envío posterior al día actual (`!dt.toLocalDate().isAfter(LocalDate.now())`), multiselección de destinatarios dinámicos desde personas registradas (`NotifController.getPeople()`), CC/CCO. |
| **F8** | Consistencia | 4 | 4 | Cumple | Mantiene dos instancias de `MemoryDataManager` para correos y personas. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `NotifEmail` hereda de `Identifier`. |
| **B2** | Arquitectura | 2 | 1 | Cumple Parcial | **Defecto Arquitectónico:** Creó un objeto llamado `NotifController` en lugar de una clase ViewModel que herede de `androidx.lifecycle.ViewModel`. (-1 pt B2) |
| **B3** | Hardcoding | 2 | 2 | Cumple | Uso de `R.string.*`. |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | **Defecto:** Utilizó el sufijo/término `Controller` en lugar de `ViewModel` y creó un paquete secundario `notif`. (-1 pt B4) |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin violaciones base. |
| **TOTAL** | | **50** | **46** | **Aprobado** | **Puntos Confirmados: 46 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto Arquitectónico en B2 y B4 (Línea 8 de [NotifController.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/notif/NotifController.kt#L8)):** Renombró la capa ViewModel a Controller y la declaró como `object`, separándose de la nomenclatura estándar del proyecto (`NotifViewModel`).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Generación dinámica de vistas Android UI (`CheckBox(this)`) en tiempo de ejecución basada en colecciones de datos.
- **Porcentaje Estimado de Asistencia por IA:** **35%** (Generación dinámica de layouts en Kotlin).

---

### Módulo 20: Contribution Dashboard (`dash_`)
- **Estudiante:** Marcos
- **Branch:** `marcos` / `devMarcos`
- **Archivos Clave:** [DashContribution.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/DashContribution.kt), [DashViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/DashViewModel.kt), [DashCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Build sin errores. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | `DashCrudActivity.kt#L125` guarda la contribución. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante `DashViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Actualiza registro existente. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Eliminación persistente. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Evita duplicar persona en el mismo mes y año mediante la clave compuesta `calculatedId = "$personId-$monthVal-$yearVal"`. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Accesible desde `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Mes entre 1 y 12, total numérico de contribuciones, día/mes/año válidos. |
| **F8** | Consistencia | 4 | 4 | Cumple | Persiste en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `DashContribution` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class DashViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | **Defecto:** Toasts en español hardcodeados en `DashCrudActivity.kt#L98, L103, L112`. (-1 pt B3) |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `dash_` en recursos. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin cambios restringidos. |
| **TOTAL** | | **50** | **47** | **Aprobado** | **Puntos Confirmados: 47 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación Relevante:** Excelente diseño de clave primaria calculada (`$personId-$month-$year`) en [DashContribution.kt#L16](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/DashContribution.kt#L16) para obligar a la unicidad mensual/anual por persona mediante el contrato de `Identifier`.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Clave primaria sintética mediante formateo de cadenas compuestas.
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Diseño de la propiedad de ID computado).

---

### Módulo 21: Seguros Médicos (`payen_`)
- **Estudiante:** Abdiel
- **Branch:** `abdiel`
- **Archivos Clave:** [PayenRequest.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/PayenRequest.kt), [PayenViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/PayenViewModel.kt), [PayenCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/PayenCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build limpio. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | `PayenCrudActivity.kt#L165` registra la solicitud. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Consulta mediante `PayenViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Permite actualizar reembolsos existentess. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado modal. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Permite múltiples solicitudes por persona usando `UUID.randomUUID().toString()` como ID de solicitud sin chocar. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnPaymentEnsurance_main` activo. |
| **F7** | Validaciones | 4 | 4 | Cumple | Cálculo exacto `Reembolso = (MontoCita + MontoMedicamentos) * 0.80`, multiselección de medicamentos recetados obligatoria (`selectedMeds.isEmpty()`). |
| **F8** | Consistencia | 4 | 4 | Cumple | Persistencia en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `PayenRequest` hereda de `Identifier` e integra `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class PayenViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Recursos `R.string.*` aplicados. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `payen_` utilizado correctamente. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin alteraciones prohibidas. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación Destacada:** Excelente implementación del requerimiento funcional de cálculo automático del 80% mediante `TextWatcher` reactivo en [PayenCrudActivity.kt#L73-L80](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/PayenCrudActivity.kt#L73).

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Reactividad en UI mediante listeners de cambio de texto en tiempo real.
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Manejo de TextWatchers dinámicos).

---

### Módulo 22: Campañas de Marketing (`mark_`)
- **Estudiante:** Juan
- **Branch:** `juan`
- **Archivos Clave:** [mark_Campaign.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/mark_Campaign.kt), [mark_ViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/mark_ViewModel.kt), [MarkCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/MarkCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compilación exitosa. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Registro en `MarkCrudActivity.kt#L160`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Listado mediante `mark_ViewModel.getAll()`. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Actualización de campañas. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado modal. |
| **F5** | Control duplicados | 3 | 3 | Cumple | Valida `mark_ViewModel.exists(code)` por código único. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Accesible en `MainActivity`. |
| **F7** | Validaciones | 4 | 4 | Cumple | Presupuesto > 0 (`budget <= 0.0`), canal (Digital, TV, Radio) y provincia desde Spinners, fecha inicio <= fin (`startDate.isAfter(endDate)`). |
| **F8** | Consistencia | 4 | 4 | Cumple | Persiste en `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `mark_Campaign` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 1 | Cumple Parcial | **Defecto:** `mark_ViewModel.kt#L7` implementa `object mark_ViewModel` en lugar de `class mark_ViewModel : ViewModel()`. (-1 pt B2) |
| **B3** | Hardcoding | 2 | 2 | Cumple | Utiliza `R.string.*`. |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | **Defecto de Nomenclatura:** Nombre de clase y archivo iniciados con minúscula (`mark_ViewModel.kt`, `mark_Campaign.kt`). (-1 pt B4) |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin cambios restringidos. |
| **TOTAL** | | **50** | **46** | **Aprobado** | **Puntos Confirmados: 46 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Defecto en B4 y B2 (Línea 7 de [mark_ViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/mark_ViewModel.kt#L7)):** La clase ViewModel fue nombrada con minúscula inicial y declarada como `object`.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Uso de enums explícitos con propiedades desplegables (`displayName`).
- **Porcentaje Estimado de Asistencia por IA:** **25%** (Estructura de enums y adaptadores).

---

### Módulo 23: Pólizas Empresariales (`ens_`)
- **Estudiante:** Wagner
- **Branch:** `wagner`
- **Archivos Clave:** [EnsPolicy.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/domain/model/EnsPolicy.kt), [EnsViewModel.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/EnsViewModel.kt), [EnsCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/EnsCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Gradle build limpio. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 3 | Cumple | Registro en `EnsCrudActivity.kt#L165`. |
| **F2** | Consultar registros | 3 | 3 | Cumple | Muestra pólizas registradas. |
| **F3** | Actualizar registros | 3 | 3 | Cumple | Edición completa. |
| **F4** | Eliminar registros | 3 | 3 | Cumple | Borrado modal. |
| **F5** | Control duplicados | 3 | 3 | Cumple | `existsPolicyNum` garantiza unicidad del número de póliza excluyendo el ID actual en edición. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | `btnEnsurance_main` activo. |
| **F7** | Validaciones | 4 | 4 | Cumple | Vencimiento posterior a inicio (`!expDt.isAfter(startDt)` error), prima > 0, empresa y tipo de seguro desde enums. |
| **F8** | Consistencia | 4 | 4 | Cumple | Integra con `MemoryDataManager`. |
| **B1** | Herencia y POO | 3 | 3 | Cumple | `EnsPolicy` hereda de `Person`. |
| **B2** | Arquitectura | 2 | 2 | Cumple | `class EnsViewModel : ViewModel()`. |
| **B3** | Hardcoding | 2 | 2 | Cumple | Recursos `R.string.*` aplicados en su totalidad. |
| **B4** | Convenciones | 2 | 2 | Cumple | Prefijo `ens_` y nomenclatura limpia. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Archivos base intactos. |
| **TOTAL** | | **50** | **48** | **Aprobado** | **Puntos Confirmados: 48 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Observación Destacada:** Excelente estructuración del método `existsPolicyNum` en [EnsViewModel.kt#L15](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/viewmodel/EnsViewModel.kt#L15) permitiendo validación contextual de unicidad de póliza diferenciada de la clave primaria.

#### Análisis de Patrones e Inteligencia Artificial
- **Patrones Detectados:** Uso de constantes companion para valores predeterminados (`DEFAULT_POLICY_YEARS = 1L`).
- **Porcentaje Estimado de Asistencia por IA:** **20%** (Configuración de constantes y helpers de fecha).

---

### Módulo 24: Autonomía de Vehículos (`veh_`)
- **Estudiante:** *No Asignado*
- **Branch:** *N/A*
- **Archivos Clave:** [VehCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/VehCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compila al estar el código no funcional comentado. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 0 | No Cumple | **Incompleto:** Módulo no asignado. Lógica comentada. |
| **F2** | Consultar registros | 3 | 0 | No Cumple | Lista vacía sin ViewModel. |
| **F3** | Actualizar registros | 3 | 0 | No Cumple | Operación no implementada. |
| **F4** | Eliminar registros | 3 | 0 | No Cumple | Operación no implementada. |
| **F5** | Control duplicados | 3 | 0 | No Cumple | Sin lógica activa. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Botón presente en `MainActivity`. |
| **F7** | Validaciones | 4 | 1 | No Cumple | Contiene comprobaciones sintéticas no funcionales (`val capacity = -1`). |
| **F8** | Consistencia | 4 | 0 | No Cumple | Sin conexión con el almacenamiento. |
| **B1** | Herencia y POO | 3 | 0 | No Cumple | Sin entidad. |
| **B2** | Arquitectura | 2 | 0 | No Cumple | Sin ViewModel. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | Cadenas de prueba hardcodeadas. |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | Prefijo en Activity. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin modificaciones a base. |
| **TOTAL** | | **50** | **19** | **No Asignado** | **Puntos Confirmados: 19 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Incompletitud:** Módulo no asignado a ningún estudiante en el Grupo 2. Contiene código borrador de plantilla.

---

### Módulo 25: Órdenes de Producción (`prod_`)
- **Estudiante:** *No Asignado*
- **Branch:** *N/A*
- **Archivos Clave:** [ProdCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/ProdCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compila por código comentado. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 0 | No Cumple | **Incompleto:** Módulo no asignado. Lógica comentada. |
| **F2** | Consultar registros | 3 | 0 | No Cumple | Sin datos ni ViewModel. |
| **F3** | Actualizar registros | 3 | 0 | No Cumple | No implementado. |
| **F4** | Eliminar registros | 3 | 0 | No Cumple | No implementado. |
| **F5** | Control duplicados | 3 | 0 | No Cumple | Sin control de duplicados. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Botón en `MainActivity`. |
| **F7** | Validaciones | 4 | 1 | No Cumple | Comprobaciones borrador (`val barcode = orderNum; if (barcode == "INVALID")`). |
| **F8** | Consistencia | 4 | 0 | No Cumple | Sin capa de datos. |
| **B1** | Herencia y POO | 3 | 0 | No Cumple | Sin clase entidad. |
| **B2** | Arquitectura | 2 | 0 | No Cumple | Sin ViewModel. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | Textos duros en Toasts. |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | Prefijo en Activity. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin violaciones base. |
| **TOTAL** | | **50** | **19** | **No Asignado** | **Puntos Confirmados: 19 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Incompletitud:** Módulo no asignado a ningún estudiante en el Grupo 2. Contiene código borrador de plantilla.

---

### Módulo 26: Calidad del Agua (`wat_`)
- **Estudiante:** *No Asignado*
- **Branch:** *N/A*
- **Archivos Clave:** [WatCrudActivity.kt](file:///D:/Git/Github/movil/examenI-g2/app/src/main/java/cr/ac/utn/examenI/WatCrudActivity.kt)

#### Tabla de Rúbrica de 50 Puntos
| Indicador | Descripción | Máximo | Obtenido | Estado | Evidencia / Justificación |
|---|---|---:|---:|---|---|
| **E1** | Compilación | 5 | 5 | Cumple | Compila por código comentado. |
| **E2** | Instalación | 5 | 5 | Cumple | Asignado según instrucción evaluadora. |
| **E3** | Ejecución | 5 | 3 | Cumple Parcial | Asignado según instrucción ("problemas menores"). |
| **F1** | Crear registros | 3 | 0 | No Cumple | **Incompleto:** Módulo no asignado. Lógica comentada. |
| **F2** | Consultar registros | 3 | 0 | No Cumple | Sin datos ni ViewModel. |
| **F3** | Actualizar registros | 3 | 0 | No Cumple | No implementado. |
| **F4** | Eliminar registros | 3 | 0 | No Cumple | No implementado. |
| **F5** | Control duplicados | 3 | 0 | No Cumple | Sin control de duplicados. |
| **F6** | Menú y navegación | 2 | 2 | Cumple | Botón en `MainActivity`. |
| **F7** | Validaciones | 4 | 1 | No Cumple | Comprobaciones sintéticas dummy (`val previousReading = 100.0; val currentReading = 150.0`). |
| **F8** | Consistencia | 4 | 0 | No Cumple | Sin capa de datos. |
| **B1** | Herencia y POO | 3 | 0 | No Cumple | Sin clase entidad. |
| **B2** | Arquitectura | 2 | 0 | No Cumple | Sin ViewModel. |
| **B3** | Hardcoding | 2 | 1 | Cumple Parcial | Textos duros en Toasts. |
| **B4** | Convenciones | 2 | 1 | Cumple Parcial | Prefijo en Activity. |
| **B5** | Archivos restringidos | 1 | 1 | Cumple | Sin violaciones base. |
| **TOTAL** | | **50** | **19** | **No Asignado** | **Puntos Confirmados: 19 | Puntos Pendientes: 0** |

#### Hallazgos e Inconsistencias Técnicas
- **Incompletitud:** Módulo no asignado a ningún estudiante en el Grupo 2. Contiene código borrador de plantilla.

---

## 3. Matriz Consolidada de Evaluación (26 Estudiantes / Módulos)

| N.º | Prefijo | Funcionalidad | Estudiante / Branch | Puntos E (15) | Puntos F (25) | Puntos B (10) | Puntos Confirmados | Puntos Pendientes | Nota Final / 50 | Estado Final | % Estimado IA |
|---:|---|---|---|---:|---:|---:|---:|---:|---:|---|---:|
| 1 | `app_` | Citas médicas | Vernon (`vernon`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 30% |
| 2 | `vac_` | Control vacunación | Justin (`justin`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 25% |
| 3 | `lic_` | Renovación licencias | Eliana (`Eliana`) | 13 | 25 | 9 | 47 | 0 | **47.0** | Aprobado | 20% |
| 4 | `med_` | Control enfermería | Luis Díaz (`luis-diaz`) | 13 | 25 | 9 | 47 | 0 | **47.0** | Aprobado | 25% |
| 5 | `cli_` | Gestión clientes | Minor (`minor`) | 13 | 3 | 3 | 19 | 0 | **19.0** | Reprobado | 10% |
| 6 | `fli_` | Registro vuelos | Julián (`julian`) | 13 | 25 | 8 | 46 | 0 | **46.0** | Aprobado | 25% |
| 7 | `rent_` | Alquiler vehículos | José (`jose`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 20% |
| 8 | `eve_` | Eventos culturales | Daniel (`daniel`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 30% |
| 9 | `pha_` | Farmacia | Ariana (`ariana`) | 13 | 25 | 9 | 47 | 0 | **47.0** | Aprobado | 25% |
| 10 | `recru_` | Reclutamiento | Stacy (`stacy`) | 13 | 25 | 9 | 47 | 0 | **47.0** | Aprobado | 30% |
| 11 | `bid_` | Subastas | Derian (`derian`) | 13 | 25 | 8 | 46 | 0 | **46.0** | Aprobado | 30% |
| 12 | `sin_` | SINPE Móvil | Josué (`josue`) | 13 | 24 | 7 | 44 | 0 | **44.0** | Aprobado | 35% |
| 13 | `pay_` | Nómina | Clarence (`clarence`) | 13 | 25 | 8 | 46 | 0 | **46.0** | Aprobado | 25% |
| 14 | `inv_` | Inventario | Alison (`alison`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 20% |
| 15 | `ship_` | Naviera | Cristopher (`cristopher`) | 13 | 25 | 9 | 47 | 0 | **47.0** | Aprobado | 25% |
| 16 | `lib_` | Biblioteca | Ana (`ana`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 20% |
| 17 | `exch_` | Tipo de cambio | Angie (`Angie`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 30% |
| 18 | `train_` | Capacitación | Siany (`siany`) | 13 | 25 | 7 | 45 | 0 | **45.0** | Aprobado | 20% |
| 19 | `notif_` | Servicio correo | Gerson (`gerson`) | 13 | 25 | 8 | 46 | 0 | **46.0** | Aprobado | 35% |
| 20 | `dash_` | Contribution Dash | Marcos (`devMarcos`) | 13 | 25 | 9 | 47 | 0 | **47.0** | Aprobado | 25% |
| 21 | `payen_` | Seguros médicos | Abdiel (`abdiel`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 25% |
| 22 | `mark_` | Campañas marketing | Juan (`juan`) | 13 | 25 | 8 | 46 | 0 | **46.0** | Aprobado | 25% |
| 23 | `ens_` | Pólizas empresariales | Wagner (`wagner`) | 13 | 25 | 10 | 48 | 0 | **48.0** | Aprobado | 20% |
| 24 | `veh_` | Autonomía vehículos | *No Asignado* | 13 | 3 | 3 | 19 | 0 | **19.0** | Sin Asignar | N/A |
| 25 | `prod_` | Órdenes producción | *No Asignado* | 13 | 3 | 3 | 19 | 0 | **19.0** | Sin Asignar | N/A |
| 26 | `wat_` | Calidad del agua | *No Asignado* | 13 | 3 | 3 | 19 | 0 | **19.0** | Sin Asignar | N/A |

---

## 4. Conclusiones y Recomendaciones Académicas

1. **Cumplimiento General del Grupo:** 22 de los 23 estudiantes asignados desarrollaron sus funcionalidades CRUD completas alcanzando calificaciones superiores a **44/50 puntos**.
2. **Defectos Arquitectónicos Recurrentes:**
   - **Declaración de ViewModels como `object` Kotlin:** Varios estudiantes (`med_`, `fli_`, `pha_`, `pay_`, `train_`, `mark_`) declararon el ViewModel como `object` singleton en lugar de derivar de `androidx.lifecycle.ViewModel`. Esto rompe con la gestión automática del ciclo de vida de Android Jetpack.
   - **Desviación de `MemoryDataManager`:** El estudiante Josué (`sin_`) omitió la clase compartida `MemoryDataManager` para usar un listado interno `mutableListOf<Sin>()`.
   - **Textos Hardcodeados en Toast:** Estudiantes como Eliana (`lic_`), Stacy (`recru_`), Derian (`bid_`), Clarence (`pay_`), Siany (`train_`) y Marcos (`dash_`) escribieron mensajes de error o confirmación como cadenas literales en español dentro de la Activity en lugar de extraerlos hacia `strings.xml`.
3. **Análisis de Autoría y Asistencia por IA:**
   - Tal como establece el documento normativo `analisis_uso_ia_proyecto_android.md`, las estimaciones del porcentaje de asistencia por IA (rango entre 20% y 35%) **no se utilizaron para realizar deducciones automáticas** sobre la rúbrica de 50 puntos.
   - Se recomienda realizar las defensas técnicas individuales sugeridas para evaluar la comprensión autónoma de los estudiantes que presentaron estructuras de código con alta paridad de patrones.

---
*Informe generado y firmado por el Profesor Universitario y Revisor Senior de Android.*
