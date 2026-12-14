# Evaluación individual de los 26 módulos Android — Examen I, Grupo 2

**Proyecto:** `examenI-g2` (Kotlin, MVVM, POO)
**Rama evaluada:** `development` @ `a34101e` (todos los PR integrados al 13-12-2026). Para `cli_` se evaluó la rama `mgodoy` @ `fd624f7` porque nunca se integró.
**Proyecto base de comparación:** commit `f973fac` ("fix exam1", 21-11-2026 14:11), el último commit del profesor antes de los commits de los estudiantes.
**Fecha de revisión:** 14-12-2026
**Documentos de referencia:** `examenI_android_funcionalidades_g2.md`, `rubrica_evaluacion_ia_android.md`, `analisis_uso_ia_proyecto_android.md`

> Este informe es independiente de `informe_evaluacion_26_modulos_android.md`. Ese archivo no se modificó.

---

## Índice

1. [Metodología y evidencias](#1-metodología-y-evidencias)
2. [Criterios de puntuación aplicados](#2-criterios-de-puntuación-aplicados)
3. [Hallazgos transversales (proyecto base y fallos compartidos)](#3-hallazgos-transversales-proyecto-base-y-fallos-compartidos)
4. [Verificación de archivos restringidos](#4-verificación-de-archivos-restringidos)
5. [Evaluación por módulo](#5-evaluación-por-módulo)
6. [Módulos sin asignar (24, 25 y 26)](#6-módulos-sin-asignar-24-25-y-26)
7. [Matriz consolidada de los 26 módulos](#7-matriz-consolidada-de-los-26-módulos)
8. [Resumen del análisis de uso de IA](#8-resumen-del-análisis-de-uso-de-ia)
9. [Malas prácticas en archivos restringidos (propuestas sin aplicar)](#9-malas-prácticas-en-archivos-restringidos-propuestas-sin-aplicar)

---

## 1. Metodología y evidencias

| Paso | Qué se hizo | Evidencia |
|---|---|---|
| Atribución | Se listaron los commits de estudiantes (sin merges) desde `f973fac` hasta `HEAD` con `git log --no-merges` y `git show --numstat`. Cada archivo se asignó a su autor. | Historial Git (sección 5, campo "Commits") |
| Ramas pendientes | Se buscaron ramas remotas con commits que no están en `development`. Solo `origin/mgodoy` (cli_) tiene uno (`fd624f7`). | `git rev-list development..origin/<rama>` |
| Restricciones | Se comparó `f973fac..HEAD` en `AndroidManifest.xml`, `MainActivity.kt`, `values*/strings.xml`, `menu/`, `util/`, `Person.kt`, `Identifier.kt`, `IRepository.kt` y `MemoryManager.kt`. | `git diff --stat` sin cambios (sección 4) |
| **E1 Compilación** | Se ejecutó `gradlew assembleDebug` sobre `development`. Luego `gradlew :app:compileDebugKotlin --rerun` para obtener las advertencias. La rama `mgodoy` se compiló en un worktree temporal. | `BUILD SUCCESSFUL` en ambos casos. 0 errores. Advertencias solo en módulos sin asignar y una en `SinCrudActivity.kt:52` (API obsoleta). |
| **E2 Instalación** | **No se probó.** Se asigna **5/5** a todos los módulos por instrucción expresa del evaluador. | Instrucción del evaluador |
| **E3 Ejecución** | **No se probó.** Se asigna **3/5** ("problemas menores que no bloquean el uso principal") a todos los módulos por instrucción expresa del evaluador. | Instrucción del evaluador |
| F1–F8, B1–B5 | Análisis estático línea por línea de cada Activity, ViewModel, entidad y layout: se siguieron los flujos crear, consultar, actualizar y eliminar, y la llamada al repositorio. | Referencias `archivo:línea` en cada módulo |
| Pull Requests | No se pudo leer la descripción de los PR porque `gh` no está instalado. Los números de PR salen de los mensajes de merge. Capturas y evidencias de debugging del PR: **NV** (no forman parte de los 50 puntos). | — |

**Limitación declarada:** F1–F8 se verificaron con análisis estático y trazado de código, no con pruebas en emulador. Los defectos señalados se pueden reproducir siguiendo el código citado. Se recomienda confirmarlos en dispositivo durante la defensa.

**Sobre la nota final:** ningún indicador quedó NV, así que la nota sobre 50 se calcula para todos los módulos. Ojo: E2 y E3 vienen de una instrucción del evaluador, no de una prueba.

---

## 2. Criterios de puntuación aplicados

Se aplican los máximos exactos de la rúbrica (E1–E3 = 15; F1–F8 = 25; B1–B5 = 10). F1–F5 usan la escala 3/2/1/0. F6, F7, F8 y B1–B5 suman subcriterios, con medios puntos cuando la evidencia lo justifica.

Reglas para evitar dobles penalizaciones:

- **Validación defectuosa:** se descuenta solo en **F7**, no en F1.
- **"ViewModel" que no es `androidx.lifecycle.ViewModel`** (un `object` o una `class` con todo en `companion`): se descuenta en **B2** (arquitectura). Si la comunicación funciona, F8 no se descuenta por esto.
- **No usar `MemoryManager`:** se descuenta en **F8** (subcriterio "uso de MemoryManager") y se anota en B2 sin volver a descontar.
- **Defecto de consistencia por colisión de ID:** se descuenta en **F5** y en **F8 (consistencia)** solo cuando son impactos distintos (unicidad frente a integridad del almacenamiento).

**Subcriterios de B3 (Hardcoding):**

| Subcriterio | 1 | 0.5 | 0 |
|---|---|---|---|
| B3.1 Textos visibles | Mensajes Kotlin con `R.string` existentes **y** layout en inglés | Falla una de las dos (layout en español heredado **o** mensajes Kotlin hardcodeados) | Mensajes Kotlin hardcodeados en español **y** layout en español |
| B3.2 Sin strings nuevos ni valores arbitrarios | Sin strings nuevos y sin reglas o valores inventados | Hay números mágicos o reglas inventadas | Se agregaron strings |

> Nota: `strings.xml` solo trae títulos y mensajes genéricos. Las etiquetas de campos no tienen recurso disponible, así que ninguna etiqueta en layout puede cumplir al 100 %. Se valora que esté **en inglés** y que los **mensajes** usen los recursos existentes (sección 9).

**B4 (Convenciones):** B4.1 = nombres en inglés. B4.2 = prefijo en clases **y** en IDs XML del CRUD (0.5 si solo las clases llevan prefijo).

---

## 3. Hallazgos transversales (proyecto base y fallos compartidos)

No se atribuyen a ningún estudiante en particular. Se descuentan solo cuando el estudiante tenía que corregirlos dentro de su módulo.

| ID | Hallazgo | Evidencia | Atribución |
|---|---|---|---|
| T1 | `MemoryManager.kt` declara `class MemoryDataManager` y no un singleton. Cada `MemoryDataManager()` crea una lista distinta: si el ViewModel lo instancia por pantalla, la lista y el CRUD no comparten datos. | [MemoryManager.kt:6](app/src/main/java/cr/ac/utn/examenI/data/memory/MemoryManager.kt#L6) | Base. 22 de 23 módulos lo resuelven con `companion object` u `object`. Solo `sin_` no usa MemoryManager. |
| T2 | Los layouts base traen textos en español hardcodeados ("Cedula / ID", "Nombre", "Primer Apellido"…) e IDs sin prefijo (`txtId`, `btnSave`, `main`). | p. ej. [activity_veh_crud.xml:21](app/src/main/res/layout/activity_veh_crud.xml#L21) | Base. Cada estudiante debía traducirlos y renombrarlos en su módulo (B3/B4). |
| T3 | El CRUD base de `app_` invertía la validación de fecha (rechazaba fechas futuras cuando el escenario pide futuras) y traía mensajes en español. | `git show f973fac:app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt` | Base. Error sembrado. Vernon lo corrigió. |
| T4 | El ID del registro es la cédula de la persona (diseño base), así que una persona solo puede tener **un** registro por módulo (una cita, una compra, una puja…). | Patrón base `txtId` → `id` | Base. No se descuenta, salvo donde el escenario exige varios registros por persona y el estudiante no lo resolvió (`recru_`). |
| T5 | `.gradle/` e `.idea/` estaban versionados. Generaron conflictos y commits como "Solucion cache" o "removing .gradle y .idea". La rama `mgodoy` sigue chocando con `development` solo en esos archivos. | `git merge-tree development fd624f7` | Base/infraestructura. No se descuenta. |
| T6 | Ediciones cruzadas en módulos ajenos (no restringidos): `siany` reformateó la declaración de clase de [AppListActivity.kt](app/src/main/java/cr/ac/utn/examenI/AppListActivity.kt) (commit `6f74c17`) y `clarence` agregó un import y una línea vacía en `PayenListActivity.kt` (commit `eebafd2`). | `git show 6f74c17`, `git show eebafd2` | Se anota como observación de proceso, sin descuento. |
| T7 | Tres commits modificaron `gradle/gradle-daemon-jvm.properties` (stacy, luis-diaz, siany). No es un archivo restringido, pero está fuera del alcance del módulo. | `git show --numstat 94447ca f0a8c67 6f74c17` | Observación. |

---

## 4. Verificación de archivos restringidos

`git diff --stat f973fac HEAD` sobre los archivos restringidos solo muestra cambios en `gradle/gradle-daemon-jvm.properties`, que **no** es restringido. En el estado final **no hay cambios** en `AndroidManifest.xml`, `MainActivity.kt`, `strings.xml` (3 variantes), `menu/`, `util/`, `Person.kt`, `Identifier.kt`, `IRepository.kt` ni `MemoryManager.kt`. La rama `mgodoy` tampoco los modifica.

Hubo una incidencia en el historial que se corrigió antes de integrar: `justin` creó `util/VacLabels.kt` dentro del paquete restringido `util` (commit `dc7d8b2`) y lo eliminó en `cab3c63` ("Remove VacLabels and move field texts to layout"). En el estado final se cumple. → **B5 = 1 para todos**, con esta nota en `vac_`.

---

## 5. Evaluación por módulo

Convenciones: **C** = Cumple, **CP** = Cumple parcialmente, **NC** = No cumple, **NV** = No verificado.
Rutas: `K/` = `app/src/main/java/cr/ac/utn/examenI/`, `L/` = `app/src/main/res/layout/` (los enlaces usan la ruta completa).

En **todos** los módulos integrados:

- **E1 = 5 (C):** `assembleDebug` exitoso sobre `development`.
- **E2 = 5 (C\*):** asignado por instrucción, no probado.
- **E3 = 3 (CP\*):** asignado por instrucción, no probado.

Esas filas se repiten abreviadas en cada tabla.

---

### 5.1 Citas médicas (`app_`) — Vernon

**Branch:** `Vernon` (asignado `vernon`) · **PR:** #33 · **Commits:** `17d5619` 16:01 y `bf31a01` 16:06 (solo archivos IDE), `35dbd98` 16:39 (+430 líneas en un único commit con el trabajo real, incluido `README.md`).
**Archivos:** [AppAppointment.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/AppAppointment.kt), [AppSpecialty.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/AppSpecialty.kt), [AppViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/AppViewModel.kt), [AppCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt), [AppListActivity.kt](app/src/main/java/cr/ac/utn/examenI/AppListActivity.kt), [AppListAdapter.kt](app/src/main/java/cr/ac/utn/examenI/AppListAdapter.kt), [activity_app_crud.xml](app/src/main/res/layout/activity_app_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1 | 5 | 5 | C | Build exitoso |
| E2 | 5 | 5 | C\* | Por instrucción |
| E3 | 5 | 3 | CP\* | Por instrucción |
| F1 | 3 | 3 | C | `readForm()` valida y construye la cita; `addAppointment()` la guarda en el repositorio compartido ([AppCrudActivity.kt:112-152](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L112-L152)) |
| F2 | 3 | 3 | C | Adaptador propio con médico, especialidad y fecha; recarga en `onResume` ([AppListActivity.kt:38-41](app/src/main/java/cr/ac/utn/examenI/AppListActivity.kt#L38-L41)) |
| F3 | 3 | 3 | C | Precarga, bloquea el ID, pide confirmación y revalida; `updateAppointment` comprueba que exista ([AppCrudActivity.kt:101-110](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L101-L110)) |
| F4 | 3 | 3 | C | Pide confirmación; el botón y el menú de eliminar se ocultan si el registro es nuevo ([AppCrudActivity.kt:175-185](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L175-L185), [:198](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L198)) |
| F5 | 3 | 3 | C | Rechaza IDs duplicados en el ViewModel ([AppViewModel.kt:14-18](app/src/main/java/cr/ac/utn/examenI/viewmodel/AppViewModel.kt#L14-L18)). El escenario no define otra regla de unicidad. |
| F6 | 2 | 2 | C | Acceso desde `MainActivity` y `menu_crud` |
| F7 | 4 | 3.5 | CP | Fecha futura: 1. Hora futura (`LocalDateTime` con formato estricto, [:130](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L130)): 1. Especialidad desde el enum (spinner): 1. Campos obligatorios: **0.5**, porque no se valida el formato del correo ni del teléfono, solo que no estén vacíos ([:120-125](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L120-L125)). |
| F8 | 4 | 4 | C | `by viewModels()`, repositorio en `companion` ([AppViewModel.kt:32-34](app/src/main/java/cr/ac/utn/examenI/viewmodel/AppViewModel.kt#L32-L34)), datos consistentes, la UI se refresca |
| B1 | 3 | 2.5 | CP | Hereda de `Identifier` ✓. Responsabilidades claras ✓. **No reutiliza `Person`**: duplica nombre, apellidos, teléfono y correo ([AppAppointment.kt:5-16](app/src/main/java/cr/ac/utn/examenI/domain/model/AppAppointment.kt#L5-L16)). |
| B2 | 2 | 2 | C | ViewModel real; la Activity se limita a la UI |
| B3 | 2 | 1.5 | CP | Los mensajes usan `R.string` ✓. El layout sigue en español: "Cedula / ID", "Nombre", "Especialidad:", "Fecha y Hora" ([activity_app_crud.xml:25-83](app/src/main/res/layout/activity_app_crud.xml#L25-L83)). |
| B4 | 2 | 2 | C | Nombres en inglés; IDs `app_*` y clases `App*` |
| B5 | 1 | 1 | C | Sin cambios restringidos |
| **Total** | **50** | **46.5** | | Confirmados: 46.5 · Pendientes NV: 0 |

**Hallazgos**

| ID | Sev. | Ind. | Evidencia | Esperado / observado | Pts | Recomendación |
|---|---|---|---|---|---:|---|
| APP-1 | Media | B3 | `activity_app_crud.xml:25-89` | Textos en inglés / quedaron en español | −0.5 | Traducir hints y etiquetas |
| APP-2 | Baja | F7 | `AppCrudActivity.kt:120-125` | Correo y teléfono válidos / solo se verifica que no estén vacíos | −0.5 | `Patterns.EMAIL_ADDRESS` y largo del teléfono |
| APP-3 | Baja | B1 | `AppAppointment.kt` | Reutilizar `Person` / duplica sus campos | −0.5 | Heredar de `Person` |
| APP-4 | Info | — | `AppCrudActivity.kt:1` | El archivo empieza con BOM UTF-8 (`﻿`), distinto al resto del proyecto | 0 | Normalizar la codificación |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores observados:* (1) Kotlin idiomático avanzado (`entries`, `firstOrNull { it.text.isBlank() }`, validación por ida y vuelta `formatDateTime(date) != dateText` con un comentario explicativo en [AppCrudActivity.kt:129](app/src/main/java/cr/ac/utn/examenI/AppCrudActivity.kt#L129)). (2) Separador tipográfico "·" en [AppListAdapter.kt:26](app/src/main/java/cr/ac/utn/examenI/AppListAdapter.kt#L26). (3) BOM en un solo archivo. (4) **El `README.md` no coincide con el código**: dice que se agregó `util.kt` (ya existía y es restringido) y que la variable se renombró a `appointmentList`, pero el código usa `recyclerView` ([AppListActivity.kt:18](app/src/main/java/cr/ac/utn/examenI/AppListActivity.kt#L18)). (5) Todo el trabajo está en un solo commit de +430 líneas. (6) El código está muy pulido, pero el layout se quedó en español.
- *Explicaciones alternativas:* el estudiante pudo trabajar en otro editor o equipo (BOM, commit único) y redactar el README de memoria. El estilo avanzado puede venir de experiencia previa.
- *Porcentaje verificable:* **no determinable** (no hay declaración ni trazabilidad). Declarado: 0 % (sin declaración).
- *Nivel orientativo de indicadores:* **Alto** (no es prueba de autoría).

**Preguntas de defensa**

1. ¿Por qué compara `util.formatDateTime(date) != dateText` en la línea 130? ¿Qué entrada concreta detecta?
2. El README dice que renombró la lista a `appointmentList`, pero el código usa `recyclerView`. ¿Cuál es la versión correcta y por qué difieren?
3. ¿Por qué `repository` está dentro de un `companion object` en `AppViewModel`? ¿Qué pasaría si fuera una propiedad de instancia?
4. ¿Qué cambiaría para que `AppAppointment` herede de `Person`?

*Ejercicio práctico:* impedir dos citas con el mismo médico en la misma fecha y hora (excluyendo el registro en edición). Indique qué clases modifica.

---

### 5.2 Control de vacunación (`vac_`) — Justin

**Branch:** `justin` · **PR:** #41 · **Commits:** `dc7d8b2` 15:28 ("Add vaccination control CRUD") y `cab3c63` 16:23 ("Remove VacLabels and move field texts to layout"). Se ve evolución del trabajo.
**Archivos:** [VacVaccination.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/VacVaccination.kt), [VacVaccineType.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/VacVaccineType.kt), [VacLocation.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/VacLocation.kt), [VacViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt), [VacCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/VacCrudActivity.kt), [VacListActivity.kt](app/src/main/java/cr/ac/utn/examenI/VacListActivity.kt), [activity_vac_crud.xml](app/src/main/res/layout/activity_vac_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | Ver encabezado |
| F1 | 3 | 3 | C | `doSave` valida y guarda con `viewModel.save` ([VacCrudActivity.kt:114-155](app/src/main/java/cr/ac/utn/examenI/VacCrudActivity.kt#L114-L155)) |
| F2 | 3 | 3 | C | `getAll()` filtrado por tipo ([VacViewModel.kt:15-16](app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt#L15-L16)) |
| F3 | 3 | 3 | C | Precarga, bloquea el ID y revalida antes de `update` |
| F4 | 3 | 3 | C | Pide confirmación; no actúa si el registro es nuevo ([:157-165](app/src/main/java/cr/ac/utn/examenI/VacCrudActivity.kt#L157-L165)) |
| F5 | 3 | 3 | C | `save()` devuelve `false` si el ID existe ([VacViewModel.kt:24-28](app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt#L24-L28)) |
| F6 | 2 | 2 | C | Menú y navegación |
| F7 | 4 | 4 | C | Fecha y hora no futuras en el ViewModel ([VacViewModel.kt:39-40](app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt#L39-L40)): 1. Tipo de vacuna desde catálogo: 1. Sede desde catálogo: 1. Obligatorios (teléfono de 8 dígitos, [:125](app/src/main/java/cr/ac/utn/examenI/VacCrudActivity.kt#L125)): 1. |
| F8 | 4 | 4 | C | `ViewModelProvider` y repositorio en `companion` con un comentario que lo justifica |
| B1 | 3 | 3 | C | Hereda de `Person`; enums con `displayName` |
| B2 | 2 | 2 | C | ViewModel real con la regla de negocio dentro |
| B3 | 2 | 2 | C | Mensajes con `R.string`; layout en inglés ("ID Number", "Vaccine Type:") |
| B4 | 2 | 2 | C | IDs `vac_*`, clases `Vac*` |
| B5 | 1 | 1 | C | Estado final sin cambios. Nota: creó `util/VacLabels.kt` y luego lo eliminó (sección 4). |
| **Total** | **50** | **48** | | Confirmados: 48 · NV: 0 |

**Hallazgos:** VAC-1 (Info, B5): pasó un archivo por el paquete restringido `util` y lo revirtió antes del PR. VAC-2 (Baja, sin descuento): el teléfono se guarda como `Int` (limitación de `Person`), así que pierde ceros a la izquierda.

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* KDoc en inglés con redacción de especificación (`/** Returns false when a record with the same id already exists. */`, [VacViewModel.kt:23](app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt#L23)). Comentarios explicativos en línea ("marks the field that failed", "nothing stored yet, nothing to delete"). El comentario de [VacViewModel.kt:11](app/src/main/java/cr/ac/utn/examenI/viewmodel/VacViewModel.kt#L11) es casi idéntico al de `ship_` ([ship_MaintenanceViewModel.kt:12](app/src/main/java/cr/ac/utn/examenI/viewmodel/ship_MaintenanceViewModel.kt#L12)), de otro estudiante.
- *Evidencia de proceso a favor:* dos commits con una corrección razonada (abstracción `VacLabels` → layout) que respeta la restricción de `util`.
- *Alternativas:* buenas prácticas aprendidas; comentarios parecidos por haber trabajado en grupo.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio**.

**Preguntas de defensa**

1. ¿Por qué creó `VacLabels` en `util` y luego lo eliminó?
2. ¿Por qué `isDateTimeValid` está en el ViewModel y no en la Activity?
3. Su comentario en `VacViewModel` es casi igual al del módulo `ship_`. ¿De dónde salió esa explicación?
4. ¿Qué pasa con un teléfono que empieza con 0 al guardarse en `Person.phone`?

*Ejercicio:* impedir que la misma persona reciba el mismo tipo de vacuna dos veces en la campaña.

---

### 5.3 Renovación de licencias (`lic_`) — Eliana

**Branch:** `Eliana` · **PR:** #44 · **Commit:** `7d81285` 16:55 ("ElianaCorboba-Licencias"), un solo commit.
**Archivos:** [LicLicenseRenewal.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/LicLicenseRenewal.kt), [LicViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/LicViewModel.kt), [LicCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt), [LicListActivity.kt](app/src/main/java/cr/ac/utn/examenI/LicListActivity.kt), [activity_lic_crud.xml](app/src/main/res/layout/activity_lic_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | Ver encabezado |
| F1 | 3 | 3 | C | Guarda tras confirmación con `licViewModel.save` ([LicCrudActivity.kt:163-177](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L163-L177)) |
| F2 | 3 | 3 | C | [LicListActivity.kt:44-47](app/src/main/java/cr/ac/utn/examenI/LicListActivity.kt#L44-L47) |
| F3 | 3 | 3 | C | Precarga, bloquea el ID y llama a `update` |
| F4 | 3 | 3 | C | Pide confirmación; solo si `currentId` existe |
| F5 | 3 | 3 | C | Duplicado por ID en la Activity y en el ViewModel |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 3.5 | CP | Puntaje > 65 ([:122](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L122)): 1. Fecha y hora no futuras ([:133](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L133)): 1. Tipo de licencia en lista: 1. Obligatorios: **0.5**. Se inventa la regla "cédula de 10 dígitos" ([:111-115](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L111-L115)), que rechaza cédulas costarricenses válidas de 9 dígitos, y un teléfono inválido se guarda como 0 sin aviso ([:103](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L103)). |
| F8 | 4 | 4 | C | `by viewModels()` con repositorio en `companion` |
| B1 | 3 | 3 | C | Hereda de `Person` |
| B2 | 2 | 2 | C | ViewModel real (las validaciones están en la Activity, igual que en el base) |
| B3 | 2 | 1 | CP | B3.1 = 0: cinco mensajes hardcodeados en español ([:113](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L113), [:118](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L118), [:123](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L123), [:129](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L129), [:134](app/src/main/java/cr/ac/utn/examenI/LicCrudActivity.kt#L134)) y layout base en español sin cambios. B3.2 = 1. |
| B4 | 2 | 1.5 | CP | Clases con `Lic` ✓. IDs XML sin prefijo (`txtId`, `spnLicenseType`, `btnSave`). |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **46** | | Confirmados: 46 · NV: 0 |

**Hallazgos:** LIC-1 (Alta, B3): mensajes hardcodeados en español, lo que incumple la instrucción 3. LIC-2 (Media, F7): regla de 10 dígitos inventada. LIC-3 (Media, B4): layout sin prefijo `lic_`. LIC-4 (Baja, sin descuento): seis líneas en blanco consecutivas en [LicViewModel.kt:42-47](app/src/main/java/cr/ac/utn/examenI/viewmodel/LicViewModel.kt#L42-L47).

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* pocos. El estilo sigue el código base (mensajes en español copiados del patrón base), los imports se agregaron al final del bloque (edición manual) y hay líneas en blanco sobrantes. Nada sugiere generación automática.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿De dónde sale la regla "cédula de 10 dígitos"? ¿Qué pasa con una cédula física de 9 dígitos?
2. ¿Por qué `score <= 65` y no `< 65`? Relaciónelo con el requisito.
3. ¿Cómo reemplazaría los mensajes en español con los `R.string` existentes?
4. ¿Qué ocurre si el usuario escribe letras en "Teléfono"?

*Ejercicio:* mover la validación del puntaje al `LicViewModel` y devolver un `Boolean` a la Activity.

---

### 5.4 Control de enfermería (`med_`) — Luis Díaz

**Branch:** `luis-diaz` · **PR:** #34 · **Commits:** `f0a8c67` 16:43 y `f51b3c6` ("Solucion cache").
**Archivos:** [MedCheckup.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/MedCheckup.kt), [MedViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/MedViewModel.kt), [MedCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/MedCrudActivity.kt), [MedListActivity.kt](app/src/main/java/cr/ac/utn/examenI/MedListActivity.kt), [MedListAdapter.kt](app/src/main/java/cr/ac/utn/examenI/MedListAdapter.kt), [activity_med_crud.xml](app/src/main/res/layout/activity_med_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | `buildCheckup()` valida todos los campos ([MedCrudActivity.kt:122-190](app/src/main/java/cr/ac/utn/examenI/MedCrudActivity.kt#L122-L190)) |
| F2 | 3 | 3 | C | Adaptador propio con signos vitales y fecha; ordena por fecha ([MedViewModel.kt:10-11](app/src/main/java/cr/ac/utn/examenI/viewmodel/MedViewModel.kt#L10-L11)) |
| F3 | 3 | 3 | C | Precarga y revalida |
| F4 | 3 | 3 | C | Verifica que exista y pide confirmación ([:209-221](app/src/main/java/cr/ac/utn/examenI/MedCrudActivity.kt#L209-L221)) |
| F5 | 3 | 3 | C | Duplicado por ID ([:195-199](app/src/main/java/cr/ac/utn/examenI/MedCrudActivity.kt#L195-L199)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Formato de presión con regex `^\d{2,3}/\d{2,3}$` ([:249](app/src/main/java/cr/ac/utn/examenI/MedCrudActivity.kt#L249)) y sistólica > diastólica ([:140-143](app/src/main/java/cr/ac/utn/examenI/MedCrudActivity.kt#L140-L143)): 1. Rangos de peso, altura y oxigenación: 1. Fecha y hora con selector: 1. Obligatorios y correo: 1. |
| F8 | 4 | 4 | C | La comunicación funciona; usa MemoryManager |
| B1 | 3 | 3 | C | Hereda de `Person` |
| B2 | 2 | 1.5 | CP | `MedViewModel` es un `object`, no hereda de `androidx.lifecycle.ViewModel` ([MedViewModel.kt:7](app/src/main/java/cr/ac/utn/examenI/viewmodel/MedViewModel.kt#L7)) |
| B3 | 2 | 1.5 | CP | Mensajes con `R.string` ✓. Layout en español ("Presion Arterial", "Peso (kg)", "Estatura") ([activity_med_crud.xml:21-41](app/src/main/res/layout/activity_med_crud.xml#L21-L41)). |
| B4 | 2 | 1.5 | CP | IDs sin prefijo `med_` (`txtBP`, `txtOxygen`) |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **46.5** | | Confirmados: 46.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* `private companion object` con una regex precompilada, `Patterns.EMAIL_ADDRESS`, `parseDecimal` que acepta coma decimal, selector encadenado de fecha y hora, adaptador propio. Es código consistente y defensivo, pero el layout no se tocó (sigue en español): hay asimetría entre la calidad del Kotlin y la del XML.
- *Alternativas:* el estudiante pudo priorizar la lógica por falta de tiempo.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio**.

**Preguntas de defensa**

1. ¿Por qué además de la regex valida `pressures[0] <= pressures[1]`?
2. ¿Por qué `MedViewModel` es un `object`? ¿Qué se pierde frente a un `androidx.lifecycle.ViewModel`?
3. ¿Qué hace `parseDecimal` y por qué reemplaza la coma?
4. ¿Por qué el campo de fecha tiene `isFocusable = false`?

*Ejercicio:* calcular y mostrar el IMC (peso / altura²) en el listado.

---

### 5.5 Gestión de clientes (`cli_`) — Minor

**Branch:** `mgodoy` (asignado `minor`) · **PR:** ninguno integrado · **Commit:** `fd624f7` 16:24 ("Examen1 Minor"), **no está en `development`**. Se compiló en su rama: `BUILD SUCCESSFUL`. Con `development` solo choca en archivos `.gradle/` e `.idea/`.
**Archivos (rama `mgodoy`):** `domain/model/CliClient.kt`, `viewmodel/CliViewModel.kt`, `CliCrudActivity.kt`, `CliListActivity.kt`, `activity_cli_crud.xml` (se leen con `git show fd624f7:<ruta>`)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1 | 5 | 5 | C | Compila en su rama (en `development` el módulo sigue siendo el stub base) |
| E2/E3 | 10 | 8 | C\*/CP\* | Por instrucción |
| F1 | 3 | 3 | C | `doSave` valida y llama a `CliViewModel.add` (CliCrudActivity.kt:100-166) |
| F2 | 3 | 3 | C | `ListAdapter` con `"$companyName ($corporateId)"` |
| F3 | 3 | 3 | C | Precarga; bloquea el ID y la cédula jurídica; `update` |
| F4 | 3 | 3 | C | Pide confirmación |
| F5 | 3 | 2 | CP | Cédula jurídica única ✓ (CliViewModel.kt:23-27), pero **no se valida que el ID del registro sea único** (CliCrudActivity.kt:154-159): dos clientes con el mismo `id` y distinta cédula producen dos entradas con el mismo ID en `MemoryDataManager`. |
| F6 | 2 | 1 | CP | Funciona en su rama, pero **no está accesible en el proyecto integrado** (sin PR) |
| F7 | 4 | 2.5 | CP | Formato oficial de la cédula jurídica (3-XXX-XXXXXX): solo `\d{10}` (CliCrudActivity.kt:120): 0.5. Catálogo de servicios: **0**, implementa Consulting/Support/Development/Maintenance en lugar de Internet empresarial, Telefonía IP, Hosting y Soporte técnico (CliCrudActivity.kt:126-129). Al menos un servicio: 1. Dirección provincia/cantón/distrito obligatoria: 1. |
| F8 | 4 | 3 | CP | Comunicación 1, MemoryManager 1, refresco de UI 1. Consistencia e integración: **0**, el módulo no forma parte del entregable integrado. |
| B1 | 3 | 3 | C | Hereda de `Person` y redefine `fullName` |
| B2 | 2 | 1.5 | CP | `CliViewModel` es una clase simple con todo en `companion`, no un ViewModel (CliViewModel.kt:8) |
| B3 | 2 | 1.5 | CP | Mensajes con `R.string` ✓. Layout mezclado: "Nombre Empresa", "Servicios:", "Cedula / ID" (activity_cli_crud.xml:21, 29, 35). |
| B4 | 2 | 2 | C | IDs `cli_*`, clase `Cli*`, nombres en inglés |
| B5 | 1 | 1 | C | Sin cambios restringidos en la rama |
| **Total** | **50** | **42.5** | | Confirmados: 42.5 · NV: 0 |

**Hallazgos:** CLI-1 (Crítica, proceso, F6/F8): rama sin integrar y con nombre distinto al asignado. CLI-2 (Alta, F7): catálogo de servicios incorrecto. CLI-3 (Media, F5): ID de registro no validado como único. CLI-4 (Baja): asignación duplicada de `cli_txtCompanyName` (CliCrudActivity.kt:56-57). CLI-5 (Baja): los servicios se guardan en español ("Consultoría") pero se muestran en inglés ("Consulting").

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. Hay errores de copiar y pegar (línea duplicada), mezcla de idiomas en datos y etiquetas, y un catálogo que no corresponde al enunciado. Son errores típicamente manuales.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿Por qué su rama se llama `mgodoy` y no se creó el PR hacia `development`?
2. ¿Cuál es el formato oficial de la cédula jurídica y cómo lo validaría?
3. ¿Qué pasa si registra dos clientes con el mismo ID y distinta cédula jurídica?
4. ¿Por qué guarda "Consultoría" pero muestra "Consulting"?

*Ejercicio:* reemplazar los cuatro servicios por los del enunciado manteniendo la regla de "al menos uno".

---

### 5.6 Registro de vuelos (`fli_`) — Julián

**Branch:** `julian` · **PR:** #24 · **Commits:** `8382223` 14:31 ("fli: fix origin/dest logic bug and translate strings to English") y `dca7517` 14:59 ("fli: implement FliFlight model, FliViewModel, and complete CRUD operations").
**Archivos:** [FliFlight.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/FliFlight.kt), [FliViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/FliViewModel.kt), [FliCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt), [FliListActivity.kt](app/src/main/java/cr/ac/utn/examenI/FliListActivity.kt), [activity_fli_crud.xml](app/src/main/res/layout/activity_fli_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [FliCrudActivity.kt:93-155](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L93-L155) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | Precarga con la posición de cada país en los spinners |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Duplicado por ID ([:144](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L144)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Número de vuelo `^[A-Z]{2}\d{4}$` con mayúsculas forzadas ([:101](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L101), [:117](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L117)): 1. Fecha futura ([:124](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L124)): 1. Origen distinto de destino ([:112](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L112)): 1. Listas de países y obligatorios: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Person` y usa el enum `Country` del proyecto |
| B2 | 2 | 1.5 | CP | `object FliViewModel` ([FliViewModel.kt:8](app/src/main/java/cr/ac/utn/examenI/viewmodel/FliViewModel.kt#L8)) |
| B3 | 2 | 1.5 | CP | Layout en inglés ✓, pero los mensajes están hardcodeados en inglés ([:105](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L105), [:113](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L113), [:119](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L119), [:125](app/src/main/java/cr/ac/utn/examenI/FliCrudActivity.kt#L125)) |
| B4 | 2 | 1.5 | CP | IDs sin prefijo (`txtFlightNum`, `spnOriginCountry`) |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **46.5** | | Confirmados: 46.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* mensajes de commit con formato *Conventional Commits* en inglés ("fli: implement …, and complete CRUD operations"), poco común en el grupo. El primer commit (14:31) es anterior a crear el modelo y el ViewModel, lo que muestra evolución. El código es sencillo y sigue el patrón base.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo–Medio**.

**Preguntas de defensa**

1. ¿Cuál fue el "origin/dest logic bug" que corrigió en `8382223`?
2. ¿Por qué aplica `uppercase()` antes de la regex?
3. ¿Cómo mostraría los mensajes de error sin hardcodearlos, usando solo los strings existentes?
4. ¿Qué diferencia práctica hay entre su `object FliViewModel` y un `ViewModel` de Android?

*Ejercicio:* impedir dos reservas de la misma persona en el mismo vuelo y fecha.

---

### 5.7 Alquiler de vehículos (`rent_`) — José

**Branch:** `jose` · **PR:** #25 · **Commits:** `4959a12` 15:16 (modelo y ViewModel), `663b48a` 16:00 (CRUD), `c17dd1c` (cache), `84fecca` 16:41 (lista y layout). Desarrollo incremental.
**Archivos:** [Rent.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/Rent.kt), [RentViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/RentViewModel.kt), [RentCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/RentCrudActivity.kt), [RentListActivity.kt](app/src/main/java/cr/ac/utn/examenI/RentListActivity.kt), [activity_rent_crud.xml](app/src/main/res/layout/activity_rent_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [RentCrudActivity.kt:89-136](app/src/main/java/cr/ac/utn/examenI/RentCrudActivity.kt#L89-L136) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | — |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Duplicado por ID ([:125](app/src/main/java/cr/ac/utn/examenI/RentCrudActivity.kt#L125)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 2.5 | CP | Lista con los 4 tipos (Hatchback, Sedan, SUV como todo terreno, Microbus): 1. Placa y licencia obligatorias: 1. Datos personales válidos: 0.5 (teléfono inválido se guarda como 0). Kilometraje numérico no negativo: **0**, un texto inválido se guarda como 0.0 sin aviso ([:107-108](app/src/main/java/cr/ac/utn/examenI/RentCrudActivity.kt#L107-L108)). |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Person` |
| B2 | 2 | 1.5 | CP | `RentViewModel` hereda de `ViewModel` pero todo está en `companion`; nunca se instancia ([RentViewModel.kt:8-30](app/src/main/java/cr/ac/utn/examenI/viewmodel/RentViewModel.kt#L8-L30)) |
| B3 | 2 | 1.5 | CP | Mensajes ✓. Layout en español ("Nombre Conductor", "Tipo de Vehiculo:", "Placa:", "Kilometraje:") |
| B4 | 2 | 2 | C | IDs `rent_*` en el CRUD; clases `Rent*` |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **45.5** | | Confirmados: 45.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. Cuatro commits incrementales con mensajes informales en español que describen el avance real ("se sube el rendcrudactivity modificado para que guarde"). El código es simple y cercano al base.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿Qué pasa si escribe "abc" en kilometraje? ¿Cómo lo corregiría?
2. ¿Por qué `RentViewModel` hereda de `ViewModel` si nunca lo instancia?
3. ¿Qué problema resolvió el commit `84fecca`?

*Ejercicio:* validar el formato de la placa (p. ej. `ABC-123` o seis dígitos) y que el kilometraje sea ≥ 0.

---

### 5.8 Eventos culturales (`eve_`) — Daniel

**Branch:** `daniel` · **PR:** #45 · **Commit:** `362ff61` 16:57 ("Fix Events CRUD errors and implement validations"), uno solo.
**Archivos:** [EveEvent.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/EveEvent.kt), [EveViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/EveViewModel.kt), [EveCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/EveCrudActivity.kt), [EveListActivity.kt](app/src/main/java/cr/ac/utn/examenI/EveListActivity.kt), [activity_eve_crud.xml](app/src/main/res/layout/activity_eve_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | Todos los campos obligatorios ([EveCrudActivity.kt:116-126](app/src/main/java/cr/ac/utn/examenI/EveCrudActivity.kt#L116-L126)) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | Pide confirmación |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Asiento único por evento (lugar + tipo + fecha y hora + asiento), excluyendo el propio registro ([:128-134](app/src/main/java/cr/ac/utn/examenI/EveCrudActivity.kt#L128-L134)); además, duplicado por ID |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Lista Teatro/Cine/Concierto: 1. Regla del asiento: 1. Asiento numérico > 0: 1. Fecha válida y obligatorios: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Person` |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` ([EveViewModel.kt:9](app/src/main/java/cr/ac/utn/examenI/viewmodel/EveViewModel.kt#L9)) |
| B3 | 2 | 1.5 | CP | Mensajes ✓. Layout en español y tipos visibles en español ("Teatro", "Cine", "Concierto", [:36](app/src/main/java/cr/ac/utn/examenI/EveCrudActivity.kt#L36)). |
| B4 | 2 | 1.5 | CP | IDs sin prefijo; variable sin usar `val position = 0` ([EveListActivity.kt:48](app/src/main/java/cr/ac/utn/examenI/EveListActivity.kt#L48)) |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **46.5** | | Confirmados: 46.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos o medios. Queda código muerto (`position`), las listas visibles están en español y el formato es irregular (saltos de línea y `Toast` partidos en varias líneas). La regla del asiento está bien razonada.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿Qué campos definen "el mismo evento" en su regla de asiento y por qué?
2. ¿Por qué incluye `it.id != id` en la comparación?
3. ¿Para qué declaró `val position = 0` en `onItemClick`?

*Ejercicio:* mostrar "Asiento N – Tipo" en la segunda línea del listado.

---

### 5.9 Farmacia (`pha_`) — Ariana

**Branch:** `ariana` · **PR:** #36 · **Commit:** `0d2b95d` 16:38, uno solo.
**Archivos:** [PhaPatient.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/PhaPatient.kt), [PhaViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/PhaViewModel.kt), [PhaCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/PhaCrudActivity.kt), [PhaListActivity.kt](app/src/main/java/cr/ac/utn/examenI/PhaListActivity.kt), [activity_pha_crud.xml](app/src/main/res/layout/activity_pha_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [PhaCrudActivity.kt:108-187](app/src/main/java/cr/ac/utn/examenI/PhaCrudActivity.kt#L108-L187) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | — |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Duplicado por ID (limitación T4: un paciente, una compra) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Multiselección crema/pastillas/jarabe: 1. Al menos un medicamento ([:147](app/src/main/java/cr/ac/utn/examenI/PhaCrudActivity.kt#L147)): 1. Fecha no futura ([:136](app/src/main/java/cr/ac/utn/examenI/PhaCrudActivity.kt#L136)): 1. Monto ≥ 0 y obligatorios: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Person` |
| B2 | 2 | 1.5 | CP | `object PhaViewModel` |
| B3 | 2 | 1.5 | CP | Mensajes ✓. Layout en español ("Crema", "Pastillas", "Jarabe", "Monto Total:"). |
| B4 | 2 | 0.5 | NC | **Identificadores en español** (`chkCrema`, `chkPastillas`, `chkJarabe`, [:30-32](app/src/main/java/cr/ac/utn/examenI/PhaCrudActivity.kt#L30-L32)) e IDs XML sin prefijo |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **45.5** | | Confirmados: 45.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. Nombres en español, formato muy vertical (cada argumento en su propia línea) y un mensaje de commit mezclado español/inglés ("Implementacion de Farmacia su CRUD and las validaciones").
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿Por qué guarda "Cream/Pills/Syrup" si la pantalla muestra "Crema/Pastillas/Jarabe"?
2. ¿Cómo permitiría que un mismo paciente registre varias compras?
3. ¿Qué diferencia hay entre su `object PhaViewModel` y una clase `ViewModel`?

*Ejercicio:* calcular el monto total automáticamente a partir de un precio fijo por medicamento seleccionado.

---

### 5.10 Reclutamiento (`recru_`) — Stacy

**Branch:** `stacy` · **PR:** #43 · **Commit:** `94447ca` 16:55 ("Examen de Stacy"), uno solo.
**Archivos:** [Recruitment.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/Recruitment.kt), [RecruViewModel.kt](app/src/main/java/cr/ac/utn/examenI/RecruViewModel.kt) (en la raíz, no en `viewmodel/`), [RecruCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt), [RecruListActivity.kt](app/src/main/java/cr/ac/utn/examenI/RecruListActivity.kt), [activity_recru_crud.xml](app/src/main/res/layout/activity_recru_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [RecruCrudActivity.kt:129-221](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L129-L221) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | Precarga y actualiza (el defecto de clave se descuenta en F5 y F8) |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 2 | CP | Comprueba persona + empresa ([:181-186](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L181-L186)), pero el ID del registro es la cédula: una segunda postulación de la misma persona a **otra** empresa (que es válida) se guarda con un ID repetido. |
| F6 | 2 | 1 | CP | **Infla `menu_list` (vacío) en lugar de `menu_crud`** ([:235](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L235)): no hay Guardar/Eliminar en la barra. Solo funcionan los botones. |
| F7 | 4 | 4 | C | Regla persona + empresa: 1. Fecha no futura ([:159](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L159)): 1. Multiselección de roles: 1. Obligatorios, salario > 0 y experiencia ≥ 0: 1. |
| F8 | 4 | 3 | CP | Consistencia: **0**. Con IDs repetidos, `getById` devuelve el primero y `update`/`delete` (`removeIf`) borran **todas** las postulaciones de esa persona. |
| B1 | 3 | 2.5 | CP | Hereda de `Person` ✓. El ViewModel no tiene tipos (`Identifier`) y está en el paquete raíz ([RecruViewModel.kt:7-31](app/src/main/java/cr/ac/utn/examenI/RecruViewModel.kt#L7-L31)). |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` |
| B3 | 2 | 1 | CP | B3.1 = 0: siete mensajes hardcodeados en español ([:139](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L139), [:145](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L145), [:150](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L150), [:155](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L155), [:162](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L162), [:169](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L169), [:189](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L189)) más uno en inglés ([:92](app/src/main/java/cr/ac/utn/examenI/RecruCrudActivity.kt#L92)); layout en español. |
| B4 | 2 | 0.5 | NC | `chkRedes`, `chkSeguridad` en español; IDs sin prefijo |
| B5 | 1 | 1 | C | Modificó `gradle-daemon-jvm.properties` (no restringido, T7) |
| **Total** | **50** | **41.5** | | Confirmados: 41.5 · NV: 0 |

**Hallazgos:** RECRU-1 (Alta, F5/F8): colisión de IDs. Corrección: usar un ID propio (`UUID`) y guardar la cédula en otro campo. RECRU-2 (Alta, F6): menú incorrecto. RECRU-3 (Alta, B3): mensajes en español.

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. Mensajes en español escritos a mano, idiomas mezclados, un error de menú típico de copiar y pegar y un ViewModel fuera de su paquete.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. Si Ana (ID 1) se postula a Empresa A y luego a Empresa B, ¿cuántos registros con ID 1 hay en el repositorio? ¿Qué pasa al eliminar uno?
2. ¿Por qué no aparece Guardar/Eliminar en la barra de su CRUD?
3. ¿Por qué `RecruViewModel` está fuera de la carpeta `viewmodel`?

*Ejercicio:* cambiar la clave del registro a un ID generado y mantener la regla persona + empresa.

---

### 5.11 Subastas (`bid_`) — Derian

**Branch:** `derian` · **PR:** #31 · **Commit:** `8d8b0a2` 16:29 ("Examen01"), uno solo.
**Archivos:** [Bid.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/Bid.kt), [Bid_ViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/Bid_ViewModel.kt), [BidCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt), [BidListActivity.kt](app/src/main/java/cr/ac/utn/examenI/BidListActivity.kt), [activity_bid_crud.xml](app/src/main/res/layout/activity_bid_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | Construye y guarda ([BidCrudActivity.kt:98-154](app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt#L98-L154)) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | El máximo excluye el propio registro ([:125-129](app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt#L125-L129)) |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | `existsById` ([:139](app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt#L139)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 2.5 | CP | Monto mayor a la puja anterior por artículo ([Bid_ViewModel.kt:38-42](app/src/main/java/cr/ac/utn/examenI/viewmodel/Bid_ViewModel.kt#L38-L42)): 1. Fecha no futura: 1. Lista de artículos: 0.5 (la descripción es libre y no está ligada al artículo). Obligatorios: **0**, se puede guardar con ID y nombre vacíos. |
| F8 | 4 | 3.5 | CP | Consistencia 0.5: `dateTime` se guarda como `String` ([Bid.kt:14](app/src/main/java/cr/ac/utn/examenI/domain/model/Bid.kt#L14)) |
| B1 | 3 | 2.5 | CP | Hereda de `Person` ✓. Tipo inadecuado para la fecha. |
| B2 | 2 | 2 | C | `by viewModels()` con métodos de instancia y la lógica del máximo en el ViewModel |
| B3 | 2 | 1.5 | CP | Layout en inglés ✓. Mensajes hardcodeados en español ([:121](app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt#L121), [:132](app/src/main/java/cr/ac/utn/examenI/BidCrudActivity.kt#L132)). |
| B4 | 2 | 1 | CP | Errores de nombre: "Oferrent name", `bid_tittle`, "direction" por *address* ([activity_bid_crud.xml:14](app/src/main/res/layout/activity_bid_crud.xml#L14), [:32](app/src/main/res/layout/activity_bid_crud.xml#L32), [:58](app/src/main/res/layout/activity_bid_crud.xml#L58)). `Bid_ViewModel` no sigue la convención de Kotlin. IDs sin prefijo. |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **44** | | Confirmados: 44 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. Errores ortográficos y léxicos ("Oferrent", "tittle", "direction") y nombres poco convencionales. Ambos son rasgos típicamente humanos. La lógica `getMaxBidAmountForArticle` es correcta y concisa.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿Por qué `dateTime` es `String` y no `LocalDateTime`? ¿Qué complica?
2. ¿Para qué sirve `excludeId` en `getMaxBidAmountForArticle`?
3. ¿Cómo marcaría automáticamente como adjudicada la puja más alta?

*Ejercicio:* asociar cada código de artículo a una descripción fija que se muestre al seleccionarlo.

---

### 5.12 SINPE Móvil (`sin_`) — Josué

**Branch:** `josue` · **PR:** #40 · **Commit:** `f7d7e58` 16:49 ("commit final"), uno solo.
**Archivos:** [SinViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/SinViewModel.kt) (contiene la entidad `Sin` y el "ViewModel"), [SinCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt), [SinListActivity.kt](app/src/main/java/cr/ac/utn/examenI/SinListActivity.kt), [activity_sin_crud.xml](app/src/main/res/layout/activity_sin_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | Advertencia: `SOFT_INPUT_ADJUST_RESIZE` obsoleto ([SinCrudActivity.kt:52](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L52)) |
| F1 | 3 | 3 | C | [SinCrudActivity.kt:148-217](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L148-L217) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | `update` por índice ([SinViewModel.kt:39-44](app/src/main/java/cr/ac/utn/examenI/viewmodel/SinViewModel.kt#L39-L44)) |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | `save()` rechaza IDs duplicados |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 3 | CP | Teléfono destino de 8 dígitos ([:168](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L168)): 1. Origen distinto de destino: 0.5 (solo si se escribe el origen, que no es obligatorio ni se valida, [:174](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L174)). Fecha no futura con selector `maxDate`: 1. Monto y obligatorios: 0.5 (acepta 0 y negativos, [:154](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L154)). |
| F8 | 4 | 3 | CP | **No usa `MemoryManager`**: guarda en su propia `mutableListOf<Sin>()` ([SinViewModel.kt:24-25](app/src/main/java/cr/ac/utn/examenI/viewmodel/SinViewModel.kt#L24-L25)). En la práctica es un repositorio nuevo, lo que el enunciado prohíbe. |
| B1 | 3 | 1 | NC | Hereda de `Identifier` ✓. La entidad está declarada dentro del archivo del ViewModel ([SinViewModel.kt:6-23](app/src/main/java/cr/ac/utn/examenI/viewmodel/SinViewModel.kt#L6-L23)) y duplica los campos de `Person` en vez de heredarlos. |
| B2 | 2 | 1.5 | CP | Es un `object`, no un ViewModel (−0.5). El no uso de MemoryManager ya se descontó en F8. |
| B3 | 2 | 0.5 | NC | Mensajes hardcodeados en español ([:107](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L107), [:158](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L158), [:164](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L164), [:170](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L170), [:175](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L175), [:180](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L180), [:186](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L186)) y layout en español. Reglas inventadas: cédula de 9 dígitos ([:162](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L162)) y tope de 100 000 ([:179](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L179)). |
| B4 | 2 | 1.5 | CP | Nombres en inglés; IDs sin prefijo; `txtPhone` declarado pero comentado ([:59](app/src/main/java/cr/ac/utn/examenI/SinCrudActivity.kt#L59)) |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **41.5** | | Confirmados: 41.5 · NV: 0 |

**Hallazgos:** SIN-1 (Crítica, F8): no usa MemoryManager e implementa su propio almacenamiento. SIN-2 (Alta, B1): entidad dentro del archivo del ViewModel. SIN-3 (Alta, B3): mensajes en español y reglas inventadas. SIN-4 (Media, F7): monto sin validar como > 0.

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* mixtos. El selector con `maxDate` y la doble validación están bien hechos, pero hay código comentado, reglas de negocio inventadas y mensajes en español a mano. El mensaje "commit final" no describe el cambio.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo–Medio**.

**Preguntas de defensa**

1. ¿Por qué no usó `MemoryDataManager` como exige el enunciado?
2. ¿De dónde salen el límite de 100 000 y la cédula de 9 dígitos?
3. ¿Qué pasa si el monto es −500?
4. ¿Por qué la entidad `Sin` está en el mismo archivo que el ViewModel?

*Ejercicio:* migrar `SinViewModel` a `MemoryDataManager` sin cambiar la Activity.

---

### 5.13 Nómina (`pay_`) — Clarence

**Branch:** `clarence` · **PR:** #26 · **Commit:** `eebafd2` 16:00 ("Modulo de Nomina _Pay"), uno solo. También tocó `PayenListActivity.kt` (T6).
**Archivos:** [PayPerson.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/PayPerson.kt) (carpeta `viewmodel/`, paquete `domain.model`), [PayViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/PayViewModel.kt), [PayCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt), [PayListActivity.kt](app/src/main/java/cr/ac/utn/examenI/PayListActivity.kt), [activity_pay_crud.xml](app/src/main/res/layout/activity_pay_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [PayCrudActivity.kt:98-168](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L98-L168) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | — |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Duplicado por ID |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 3.5 | CP | IBAN de Costa Rica `^CR\d{20}$` ([:124](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L124)): 1. Mes entre 1 y 12: 1. Mes no posterior al actual: 0.5 (no hay año, así que en enero no se puede registrar diciembre del año anterior, [:131-138](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L131-L138)). Lista de bancos: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 2.5 | CP | Hereda de `Person` ✓. El archivo está en `viewmodel/` pero declara `package ...domain.model`. |
| B2 | 2 | 1.5 | CP | `object PayViewModel` |
| B3 | 2 | 1 | CP | Mensajes hardcodeados en español ([:114](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L114), [:119](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L119), [:126](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L126), [:132](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L132), [:136](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L136)) y layout en español |
| B4 | 2 | 1.5 | CP | IDs sin prefijo |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **45** | | Confirmados: 45 · NV: 0 |

**Hallazgos:** PAY-1 (Media): validación duplicada; [:113-116](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L113-L116) y [:118-121](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L118-L121) comprueban casi lo mismo. PAY-2 (Baja): el comentario de [:123](app/src/main/java/cr/ac/utn/examenI/PayCrudActivity.kt#L123) dice "o formato internacional ([A-Z]{2}\d{15,30})" pero la regex solo acepta CR.

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* **el comentario no coincide con el código** (describe una alternativa internacional que no existe), hay un bloque de validación duplicado y un mensaje de error con un IBAN de ejemplo completo y realista. Son patrones compatibles con haber pegado y editado código sugerido.
- *Alternativas:* el estudiante pudo simplificar la regex después y olvidar actualizar el comentario.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio**.

**Preguntas de defensa**

1. Explique la estructura del IBAN costarricense (CR + 2 dígitos de control + …).
2. Su comentario menciona un formato internacional. ¿Por qué no está implementado?
3. ¿Por qué hay dos `if` casi iguales en las líneas 113 y 118?
4. ¿Cómo validaría "mes no posterior al actual" si el mes es de otro año?

*Ejercicio:* agregar un campo de año y validar que (año, mes) no sea posterior al actual.

---

### 5.14 Inventario (`inv_`) — Alison

**Branch:** `alison` · **PR:** #37 · **Commit:** `2eac3e9` 16:46 ("Implement inventory CRUD and validations"), uno solo.
**Archivos:** [InvInventory.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/InvInventory.kt), [InvViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/InvViewModel.kt), [InvCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/InvCrudActivity.kt), [InvListActivity.kt](app/src/main/java/cr/ac/utn/examenI/InvListActivity.kt), [activity_inv_crud.xml](app/src/main/res/layout/activity_inv_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [InvCrudActivity.kt:112-202](app/src/main/java/cr/ac/utn/examenI/InvCrudActivity.kt#L112-L202) |
| F2 | 3 | 3 | C | Ordenado por fecha ([InvListActivity.kt:43-48](app/src/main/java/cr/ac/utn/examenI/InvListActivity.kt#L43-L48)) |
| F3 | 3 | 3 | C | Pide confirmación; `update` devuelve `Boolean` |
| F4 | 3 | 3 | C | Botón y menú ocultos si el registro es nuevo |
| F5 | 3 | 3 | C | Código de producto único (clave del registro) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Fecha no futura ([:159](app/src/main/java/cr/ac/utn/examenI/InvCrudActivity.kt#L159)): 1. Lista de proveedores: 1. Responsable (ID, nombre, correo válido): 1. Cantidad > 0 y costo > 0 y finito: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Identifier` y **compone** un `Person` |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` |
| B3 | 2 | 1.5 | CP | Mensajes ✓. Layout en español; "Proveedor A/B/C" en español ([:40](app/src/main/java/cr/ac/utn/examenI/InvCrudActivity.kt#L40)). |
| B4 | 2 | 1.5 | CP | IDs sin prefijo |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **46.5** | | Confirmados: 46.5 · NV: 0 |

**Hallazgos:** INV-1 (Baja, sin descuento): restos sin efecto en [InvCrudActivity.kt:91-92](app/src/main/java/cr/ac/utn/examenI/InvCrudActivity.kt#L91-L92) (asigna `txtId` con el código de producto antes de cargar). INV-2 (Info): usar el código de producto como clave impide registrar dos ingresos del mismo producto.

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* validación exhaustiva (`isFinite()`), uso de composición en lugar de herencia y mensaje de commit en inglés técnico. También hay líneas sobrantes (91-92) que indican edición manual.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio**.

**Preguntas de defensa**

1. ¿Por qué `InvInventory` contiene un `Person` en vez de heredar de él?
2. ¿Qué hacen las líneas 91-92 de `loadExistingData`?
3. ¿En qué caso `unitCost.isFinite()` sería `false`?

*Ejercicio:* permitir varios ingresos del mismo producto con un ID de ingreso generado.

---

### 5.15 Naviera (`ship_`) — Cristopher

**Branch:** `cristopher` · **PR:** #32 · **Commit:** `d684ab1` 16:38 ("CristopherRosales-Naviera"), uno solo.
**Archivos:** [ship_ContainerMaintenance.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/ship_ContainerMaintenance.kt), [ship_ContainerType.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/ship_ContainerType.kt), [ship_Product.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/ship_Product.kt), [ship_MaintenanceViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/ship_MaintenanceViewModel.kt), [ShipCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/ShipCrudActivity.kt), [ShipListActivity.kt](app/src/main/java/cr/ac/utn/examenI/ShipListActivity.kt), [activity_ship_crud.xml](app/src/main/res/layout/activity_ship_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [ShipCrudActivity.kt:151-214](app/src/main/java/cr/ac/utn/examenI/ShipCrudActivity.kt#L151-L214) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | Número de contenedor bloqueado al editar |
| F4 | 3 | 3 | C | Botón oculto si el registro es nuevo |
| F5 | 3 | 3 | C | Contenedor único al crear ([:178](app/src/main/java/cr/ac/utn/examenI/ShipCrudActivity.kt#L178)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Contenedor único: 1. Alfanumérico (regex en el ViewModel): 1. Fecha no futura (selector `maxDate` y comprobación en el ViewModel, [:120](app/src/main/java/cr/ac/utn/examenI/ShipCrudActivity.kt#L120), [:185](app/src/main/java/cr/ac/utn/examenI/ShipCrudActivity.kt#L185)): 1. Tipo húmedo/seco y producto seleccionables: 1. |
| F8 | 4 | 4 | C | `by viewModels()` con métodos de instancia |
| B1 | 3 | 3 | C | Hereda de `Identifier` y compone un `Person`; enums |
| B2 | 2 | 2 | C | ViewModel real con las reglas dentro |
| B3 | 2 | 2 | C | Sin textos hardcodeados: se **eliminaron** todos los hints y etiquetas |
| B4 | 2 | 2 | C | IDs `ship_*`, clases `ship_*`/`Ship*` |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **48** | | Confirmados: 48 · NV: 0 |

**Hallazgos:** SHIP-1 (Media, usabilidad, sin descuento en la rúbrica): el formulario **no tiene etiquetas ni hints**. Las tres `TextView` `ship_lbl*` están vacías ([activity_ship_crud.xml:69-73](app/src/main/res/layout/activity_ship_crud.xml#L69-L73)), así que el usuario no sabe qué escribir en cada campo. Se cumple la letra de "no hardcodear" a costa de la usabilidad. Conviene comentarlo en la defensa. SHIP-2 (Baja): clases como `ship_ContainerMaintenance` no siguen la convención PascalCase de Kotlin.

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* función genérica `buildSpinnerAdapter<T>` ([:94-98](app/src/main/java/cr/ac/utn/examenI/ShipCrudActivity.kt#L94-L98)), propiedad calculada `isNewRecord` y comentarios por bloque ("// Required fields and numeric formats", "// Container number must be unique (only when creating)"). El comentario de [ship_MaintenanceViewModel.kt:12](app/src/main/java/cr/ac/utn/examenI/viewmodel/ship_MaintenanceViewModel.kt#L12) es casi idéntico al de `vac_`.
- *Alternativas:* buena formación previa; trabajo colaborativo con otro estudiante.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio–Alto**.

**Preguntas de defensa**

1. ¿Por qué eliminó todos los hints? ¿Cómo sabe el usuario qué campo llena?
2. Explique `buildSpinnerAdapter<T>`: ¿qué ventaja da el genérico?
3. ¿Por qué validar la fecha en el selector y además en el ViewModel?
4. Su comentario en el ViewModel coincide con el del módulo `vac_`. ¿Cómo lo explica?

*Ejercicio:* validar que la temperatura esté en un rango según el tipo (p. ej. húmedo de −30 a 10 °C).

---

### 5.16 Biblioteca (`lib_`) — Ana

**Branch:** `ana` · **PR:** #39 · **Commit:** `39f0d27` 16:46 ("Problema #16"), uno solo, del autor Git `Ruth-128`.
**Archivos:** [LibReservation.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/LibReservation.kt), [LibViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/LibViewModel.kt), [LibCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/LibCrudActivity.kt), [LibListActivity.kt](app/src/main/java/cr/ac/utn/examenI/LibListActivity.kt), [activity_lib_crud.xml](app/src/main/res/layout/activity_lib_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [LibCrudActivity.kt:92-145](app/src/main/java/cr/ac/utn/examenI/LibCrudActivity.kt#L92-L145) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | — |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Duplicado por ID |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 2.5 | CP | Devolución posterior a la reserva ([:107](app/src/main/java/cr/ac/utn/examenI/LibCrudActivity.kt#L107)): 0.5, porque una fecha mal escrita se **reemplaza en silencio** por "ahora" o "+7 días" ([:104-105](app/src/main/java/cr/ac/utn/examenI/LibCrudActivity.kt#L104-L105)) y la regla se puede saltar. Multiselección de libros: 0.5 (no exige al menos uno). Sede: 1. Obligatorios: 0.5. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Person` |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` |
| B3 | 2 | 1.5 | CP | Mensajes ✓. Layout en español, títulos en español y la etiqueta "Branch:" hardcodeada en el modelo ([LibReservation.kt:20](app/src/main/java/cr/ac/utn/examenI/domain/model/LibReservation.kt#L20)). |
| B4 | 2 | 1.5 | CP | IDs sin prefijo |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **45** | | Confirmados: 45 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. Implementación mínima (+28 líneas en la Activity), valores por defecto silenciosos y un mensaje de commit poco descriptivo. El autor Git (`Ruth-128`) no coincide con el nombre asignado, así que conviene confirmar la autoría.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿Qué pasa si escribe "mañana" en la fecha de devolución?
2. ¿Quién es `Ruth-128` en el historial Git?
3. ¿Cómo exigiría seleccionar al menos un libro?

*Ejercicio:* rechazar fechas con formato inválido en vez de usar valores por defecto.

---

### 5.17 Tipo de cambio (`exch_`) — Angie

**Branch:** `Angie` · **PR:** #27 · **Commit:** `e3b3ab4` 16:14 ("AngieSalas-Exchange"), uno solo, del autor Git `Null_Gavreel`.
**Archivos:** [ExchTransaction.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/ExchTransaction.kt), [ExchBank.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/ExchBank.kt), [ExchCurrencyType.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/ExchCurrencyType.kt), [ExchViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/ExchViewModel.kt), [ExchCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt), [activity_exch_crud.xml](app/src/main/res/layout/activity_exch_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | `buildTransaction()` y `persist()` ([ExchCrudActivity.kt:167-242](app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt#L167-L242)) |
| F2 | 3 | 3 | C | Ordenado por fecha |
| F3 | 3 | 3 | C | Recalcula el total al cargar |
| F4 | 3 | 3 | C | Captura excepciones |
| F5 | 3 | 3 | C | Doble control (Activity y ViewModel) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Fecha no futura ([:196](app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt#L196)): 1. Total calculado en vivo ([:119-129](app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt#L119-L129)): 1. Lista de bancos: 1. Dirección del cambio y obligatorios: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 2.5 | CP | Hereda de `Person` y el cálculo vive en el modelo ✓. `ExchCurrencyType.kt` está en `domain/model/` pero declara `package cr.ac.utn.examenI.domain` ([ExchCurrencyType.kt:1](app/src/main/java/cr/ac/utn/examenI/domain/model/ExchCurrencyType.kt#L1)). |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` |
| B3 | 2 | 2 | C | Mensajes ✓; layout en inglés; constante `PHONE_LENGTH` |
| B4 | 2 | 1.5 | CP | IDs sin prefijo |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **46.5** | | Confirmados: 46.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* **altos**. KDoc extenso en inglés en todos los archivos del modelo ([ExchTransaction.kt:5-6](app/src/main/java/cr/ac/utn/examenI/domain/model/ExchTransaction.kt#L5-L6), [:29](app/src/main/java/cr/ac/utn/examenI/domain/model/ExchTransaction.kt#L29), [:37-38](app/src/main/java/cr/ac/utn/examenI/domain/model/ExchTransaction.kt#L37-L38)). Comentarios "Not needed: …" en métodos vacíos de `TextWatcher` ([ExchCrudActivity.kt:84](app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt#L84), [:88](app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt#L88), [:99](app/src/main/java/cr/ac/utn/examenI/ExchCrudActivity.kt#L99)), un patrón típico de herramientas de análisis estático o asistentes. Validador de correo propio, excepciones con mensajes en el ViewModel y un `package` inconsistente.
- *Alternativas:* la estudiante pudo usar SonarLint, que exige comentar los métodos vacíos.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Alto**.

**Preguntas de defensa**

1. ¿Por qué los métodos vacíos del `TextWatcher` llevan el comentario "Not needed"?
2. Explique `calculateTotal`: ¿por qué divide en CRC→USD y redondea con `Math.round(total * 100) / 100.0`?
3. ¿Por qué `ExchCurrencyType` tiene otro `package`? ¿Compila igual?
4. ¿Quién es `Null_Gavreel`?

*Ejercicio:* agregar una comisión fija del 1 % al total y mostrarla.

---

### 5.18 Capacitación (`train_`) — Siany

**Branch:** `siany` · **PR:** #29 · **Commits:** `6f74c17` 16:17 ("Corregir módulo de capacitación") y el merge `e1028e4`. También tocó `AppListActivity.kt` (T6) y `gradle-daemon-jvm.properties` (T7).
**Archivos:** [Train.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/Train.kt), [TrainViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/TrainViewModel.kt), [TrainCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt), [TrainListActivity.kt](app/src/main/java/cr/ac/utn/examenI/TrainListActivity.kt), [activity_train_crud.xml](app/src/main/res/layout/activity_train_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [TrainCrudActivity.kt:102-164](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt#L102-L164) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | — |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Duplicado por ID |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 3.5 | CP | Fecha no anterior a la actual: 0.5. Compara fecha **y hora** (`isBefore(now)`, [:121](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt#L121)), así que rechaza una capacitación de hoy si la hora ya pasó. Multiselección de cursos: 1. Al menos un curso: 1. Obligatorios: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Person` |
| B2 | 2 | 1.5 | CP | `object TrainViewModel` |
| B3 | 2 | 1 | CP | Mensajes hardcodeados en español ([:77](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt#L77), [:108](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt#L108), [:115](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt#L115), [:122](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt#L122), [:135](app/src/main/java/cr/ac/utn/examenI/TrainCrudActivity.kt#L135)) y layout en español |
| B4 | 2 | 1.5 | CP | Prefijo aplicado a métodos y variables de forma excesiva (`train_save`, `train_item`) pero **no** a los IDs XML |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **45.5** | | Confirmados: 45.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. Aplica el prefijo de forma literal en cada identificador (interpretación manual de la regla), escribe los mensajes en español y hace un cambio de formato accidental en un archivo ajeno.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. ¿Por qué modificó `AppListActivity.kt`, que pertenece a otro módulo?
2. "Fecha no anterior a la actual": ¿debe comparar solo la fecha o también la hora?
3. ¿Dónde aplica el enunciado el prefijo `train_`: a métodos o a objetos XML?

*Ejercicio:* comparar solo `LocalDate` en la validación de la fecha.

---

### 5.19 Servicio de correo (`notif_`) — Gerson

**Branch:** `gerson` · **PR:** #38 · **Commit:** `1696358` 16:46 ("Examen 1 Gerson"), uno solo.
**Archivos:** [NotifEmail.kt](app/src/main/java/cr/ac/utn/examenI/notif/NotifEmail.kt), [NotifController.kt](app/src/main/java/cr/ac/utn/examenI/notif/NotifController.kt), [NotifCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/NotifCrudActivity.kt), [NotifListActivity.kt](app/src/main/java/cr/ac/utn/examenI/NotifListActivity.kt), [activity_notif_crud.xml](app/src/main/res/layout/activity_notif_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [NotifCrudActivity.kt:140-209](app/src/main/java/cr/ac/utn/examenI/NotifCrudActivity.kt#L140-L209) |
| F2 | 3 | 3 | C | Muestra el título como `fullName` |
| F3 | 3 | 3 | C | Recupera los destinatarios marcados |
| F4 | 3 | 3 | C | Botón oculto si el registro es nuevo |
| F5 | 3 | 3 | C | ID autoincremental; duplicado = remitente + título + fecha, excluyendo el propio registro ([NotifController.kt:26-32](app/src/main/java/cr/ac/utn/examenI/notif/NotifController.kt#L26-L32)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 3.5 | CP | Fecha de envío posterior a hoy ([:173](app/src/main/java/cr/ac/utn/examenI/NotifCrudActivity.kt#L173)): 1. Multiselección de destinatarios: 0.5 (solo lista remitentes ya registrados; el primer correo exige elegirse a sí mismo). Al menos un destinatario: 1. Obligatorios: 1. |
| F8 | 4 | 3.5 | CP | Consistencia 0.5: el remitente se guarda ([:163](app/src/main/java/cr/ac/utn/examenI/NotifCrudActivity.kt#L163)) **antes** de validar título, fecha y destinatarios, así que queda persistido aunque el guardado falle |
| B1 | 3 | 2.5 | CP | Hereda de `Identifier` y compone `Person` ✓. La entidad está en el paquete `notif`, fuera de `domain.model`. |
| B2 | 2 | 1 | CP | **No hay ViewModel**: `NotifController` es un `object` que hace de controlador (−1). Usa MemoryManager ✓. |
| B3 | 2 | 1.5 | CP | Mensajes ✓. Layout en español ("Titulo del Correo", "Destinatarios:", "Fecha Envio"). |
| B4 | 2 | 2 | C | IDs `notif_*`, clases `Notif*` |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **45** | | Confirmados: 45 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* comentarios en inglés antes de cada bloque, con frases cortas explicativas ("// One checkbox per registered person", "// If the typed id is already registered, recover its data"), checkboxes generados dinámicamente y autocompletado del remitente al perder el foco. Es un diseño original, distinto al patrón base (controlador en lugar de ViewModel).
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio**.

**Preguntas de defensa**

1. ¿Por qué creó `NotifController` en lugar de un `ViewModel`?
2. Si la validación de la fecha falla, ¿qué quedó guardado ya en el repositorio?
3. ¿Cómo se agrega un destinatario que nunca ha sido remitente?

*Ejercicio:* mover `savePerson(sender)` después de todas las validaciones.

---

### 5.20 Contribution Dashboard (`dash_`) — Marcos

**Branch:** `devMarcos` (asignado `marcos`) · **PR:** #35 · **Commits:** `824c4f7` 16:41 y `972903e` ("resolucion cache"), del autor Git `Htrasssdesd`.
**Archivos:** [DashContribution.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/DashContribution.kt), [DashViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/DashViewModel.kt), [DashCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt), [DashListActivity.kt](app/src/main/java/cr/ac/utn/examenI/DashListActivity.kt), [activity_dash_crud.xml](app/src/main/res/layout/activity_dash_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | ID compuesto `"$personId-$month-$year"` ([DashContribution.kt:16](app/src/main/java/cr/ac/utn/examenI/domain/model/DashContribution.kt#L16)) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 1 | NC | **Defecto al actualizar:** `loadExistingData` pone en `txtId` el ID **compuesto** ([DashCrudActivity.kt:68](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L68)). Al guardar se usa como `personId` ([:83](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L83)), así que el nuevo ID queda `"1-5-2026-5-2026"` ≠ `currentId`. Se borra el original y se crea otro con el ID corrupto ([:135-138](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L135-L138)), y cada edición lo alarga. |
| F4 | 3 | 3 | C | Elimina por el ID compuesto, que coincide |
| F5 | 3 | 3 | C | Persona + mes + año únicos ([:107-110](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L107-L110)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 3 | CP | No duplicar persona/mes/año: 1. Permite meses y años distintos: 1. Día/mes/año válidos: 0.5 (solo se valida el mes; día y año no, [:91-93](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L91-L93)). Total numérico y obligatorios: 0.5 (un total inválido se guarda como 0). |
| F8 | 4 | 4 | C | El defecto de consistencia ya se descontó en F3 |
| B1 | 3 | 3 | C | Hereda de `Person` con un ID derivado |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` |
| B3 | 2 | 0.5 | NC | Mensajes hardcodeados en español ([:97](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L97), [:102](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L102), [:112](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L112)) y layout en español. Año por defecto `2025` como número mágico ([:93](app/src/main/java/cr/ac/utn/examenI/DashCrudActivity.kt#L93)). |
| B4 | 2 | 1.5 | CP | IDs sin prefijo |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **42.5** | | Confirmados: 42.5 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos. La indentación de los parámetros del constructor es irregular ([DashContribution.kt:3-15](app/src/main/java/cr/ac/utn/examenI/domain/model/DashContribution.kt#L3-L15)), los mensajes están en español y hay un defecto lógico de edición que una herramienta probablemente no introduciría. El mensaje de commit es largo y describe la entrega.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo**.

**Preguntas de defensa**

1. Edite un registro tres veces y explique qué ID queda en el repositorio.
2. ¿Por qué el ID del registro incluye mes y año?
3. ¿Por qué la rama se llama `devMarcos` y el autor Git es `Htrasssdesd`?

*Ejercicio:* corregir `loadExistingData` para cargar `item.personId` en `txtId`.

---

### 5.21 Seguros médicos (`payen_`) — Abdiel

**Branch:** `abdiel` · **PR:** #42 · **Commit:** `1274c6d` 16:47 ("Implement insurance reimbursement CRUD and fix issues found during debugging"), uno solo, más el merge `8075af4`.
**Archivos:** [PayenRequest.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/PayenRequest.kt), [PayenViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/PayenViewModel.kt), [PayenCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/PayenCrudActivity.kt), [PayenListActivity.kt](app/src/main/java/cr/ac/utn/examenI/PayenListActivity.kt), [activity_payen_crud.xml](app/src/main/res/layout/activity_payen_crud.xml), [Debugging.md](Debugging.md)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [PayenCrudActivity.kt:128-200](app/src/main/java/cr/ac/utn/examenI/PayenCrudActivity.kt#L128-L200) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | `update` devuelve `Boolean` |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | ID de solicitud con `UUID`: permite varias solicitudes por persona, como pide el escenario ([:174](app/src/main/java/cr/ac/utn/examenI/PayenCrudActivity.kt#L174)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 3.5 | CP | Muestra el 80 % reembolsable ([:94-99](app/src/main/java/cr/ac/utn/examenI/PayenCrudActivity.kt#L94-L99)): 1. Multiselección de medicamentos: 1. Varias solicitudes por persona: 1. Montos válidos: 0.5 (acepta montos negativos). |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 2.5 | CP | Hereda de `Identifier` y compone `Person` ✓. **La fórmula del 80 % está duplicada** en la entidad ([PayenRequest.kt:18-19](app/src/main/java/cr/ac/utn/examenI/domain/model/PayenRequest.kt#L18-L19)) y en la Activity ([PayenCrudActivity.kt:97](app/src/main/java/cr/ac/utn/examenI/PayenCrudActivity.kt#L97)). |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` |
| B3 | 2 | 1 | CP | Mensajes ✓. Layout en español (B3.1 = 0.5). Número mágico `0.80` repetido en lugar de una constante (B3.2 = 0.5). |
| B4 | 2 | 2 | C | IDs `payen_*`, clases `Payen*` |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **45.5** | | Confirmados: 45.5 · NV: 0 |

**Hallazgo de proceso:** el commit dice "fix issues found during debugging" y agrega `Debugging.md`, pero **el archivo está vacío (0 bytes)**. No hay evidencia de debugging en el repositorio.

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* mensaje de commit en inglés que promete evidencias que no existen, `UUID` y `Boolean` de retorno bien aplicados, y la fórmula duplicada.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio**.

**Preguntas de defensa**

1. ¿Qué errores encontró al depurar y por qué `Debugging.md` está vacío?
2. ¿Por qué usó `UUID` para el ID y no la cédula?
3. ¿Por qué la fórmula del 80 % está en dos lugares?

*Ejercicio:* usar `reimbursementAmount` de la entidad en la Activity y eliminar la duplicación.

---

### 5.22 Campañas de marketing (`mark_`) — Juan

**Branch:** `juan` · **PR:** #28 · **Commits:** `083b141` 16:24 ("juan-marketing") y `183b930` ("Solucion de cache").
**Archivos:** [mark_Campaign.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/mark_Campaign.kt), [mark_Channel.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/mark_Channel.kt), [mark_Province.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/mark_Province.kt), [mark_ViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/mark_ViewModel.kt), [MarkCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/MarkCrudActivity.kt), [activity_mark_crud.xml](app/src/main/res/layout/activity_mark_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [MarkCrudActivity.kt:119-189](app/src/main/java/cr/ac/utn/examenI/MarkCrudActivity.kt#L119-L189) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | Código bloqueado al editar |
| F4 | 3 | 3 | C | — |
| F5 | 3 | 3 | C | Código único sin distinguir mayúsculas ([mark_ViewModel.kt:18-20](app/src/main/java/cr/ac/utn/examenI/viewmodel/mark_ViewModel.kt#L18-L20)) |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Presupuesto > 0 ([:138](app/src/main/java/cr/ac/utn/examenI/MarkCrudActivity.kt#L138)): 1. Canal permitido ([:144](app/src/main/java/cr/ac/utn/examenI/MarkCrudActivity.kt#L144)): 1. Inicio ≤ fin ([:157](app/src/main/java/cr/ac/utn/examenI/MarkCrudActivity.kt#L157)): 1. Provincia en lista y obligatorios: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 2.5 | CP | Hereda de `Identifier` ✓, pero **una campaña hereda de `Person`** ([mark_Campaign.kt:21](app/src/main/java/cr/ac/utn/examenI/domain/model/mark_Campaign.kt#L21)) y pasa el código de campaña como ID de persona. La relación "es-un" es incorrecta: debería componer al responsable. |
| B2 | 2 | 1.5 | CP | `object mark_ViewModel` |
| B3 | 2 | 1.5 | CP | Mensajes ✓; layout en español |
| B4 | 2 | 1.5 | CP | Clases `mark_*` ✓ (no PascalCase); IDs XML sin prefijo |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **46** | | Confirmados: 46 · NV: 0 |

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* bajos o medios. Código uniforme con `showMessage` reutilizado y enums con `displayName`, pero usa `values()` (estilo anterior a `entries`) y tiene un error de modelado (campaña "es una" persona) que se suele explicar por seguir el patrón base.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Bajo–Medio**.

**Preguntas de defensa**

1. ¿Una campaña "es una" persona? ¿Cómo modelaría al responsable?
2. ¿Qué cambia entre `startDate.isAfter(endDate)` y `!endDate.isAfter(startDate)`?
3. ¿Por qué `exists` ignora mayúsculas?

*Ejercicio:* impedir dos campañas con el mismo nombre en la misma provincia y canal.

---

### 5.23 Pólizas empresariales (`ens_`) — Wagner

**Branch:** `wagner` · **PR:** #46 · **Commit:** `76bf954` 17:04 ("Enterprise insurance policies CRUD (ens_)"), uno solo.
**Archivos:** [EnsPolicy.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/EnsPolicy.kt), [EnsCompany.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/EnsCompany.kt), [EnsInsuranceType.kt](app/src/main/java/cr/ac/utn/examenI/domain/model/EnsInsuranceType.kt), [EnsViewModel.kt](app/src/main/java/cr/ac/utn/examenI/viewmodel/EnsViewModel.kt), [EnsCrudActivity.kt](app/src/main/java/cr/ac/utn/examenI/EnsCrudActivity.kt), [EnsListActivity.kt](app/src/main/java/cr/ac/utn/examenI/EnsListActivity.kt), [activity_ens_crud.xml](app/src/main/res/layout/activity_ens_crud.xml)

| Indicador | Máx | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1/E2/E3 | 15 | 13 | C/C\*/CP\* | — |
| F1 | 3 | 3 | C | [EnsCrudActivity.kt:121-200](app/src/main/java/cr/ac/utn/examenI/EnsCrudActivity.kt#L121-L200) |
| F2 | 3 | 3 | C | — |
| F3 | 3 | 3 | C | Pide confirmación |
| F4 | 3 | 3 | C | Verifica que exista; menú oculto si el registro es nuevo ([:217](app/src/main/java/cr/ac/utn/examenI/EnsCrudActivity.kt#L217)) |
| F5 | 3 | 3 | C | Número de póliza único excluyendo el propio registro ([EnsViewModel.kt:16-20](app/src/main/java/cr/ac/utn/examenI/viewmodel/EnsViewModel.kt#L16-L20)) y duplicado por ID |
| F6 | 2 | 2 | C | — |
| F7 | 4 | 4 | C | Póliza única: 1. Vencimiento posterior al inicio ([:165](app/src/main/java/cr/ac/utn/examenI/EnsCrudActivity.kt#L165)): 1. Listas de empresa y tipo: 1. Prima > 0 y obligatorios con correo válido: 1. |
| F8 | 4 | 4 | C | — |
| B1 | 3 | 3 | C | Hereda de `Person`; enums |
| B2 | 2 | 1.5 | CP | Todo estático en `companion` |
| B3 | 2 | 2 | C | Mensajes ✓; layout en inglés; constantes `DEFAULT_POLICY_YEARS` y `MIN_PREMIUM` ([:44-47](app/src/main/java/cr/ac/utn/examenI/EnsCrudActivity.kt#L44-L47)) |
| B4 | 2 | 2 | C | IDs `ens_*`, clases `Ens*` |
| B5 | 1 | 1 | C | — |
| **Total** | **50** | **47.5** | | Confirmados: 47.5 · NV: 0 |

**Hallazgo (Info):** el ID del registro es la cédula del asegurado, así que un asegurado no puede tener dos pólizas (T4).

**Análisis de uso de IA (sin efecto en la nota)**

- *Indicadores:* constantes con nombre en `companion`, layout traducido por completo, mensaje de commit con formato "Feature (prefix)" y un último commit muy cercano al cierre (17:04). La implementación es homogénea y no tiene restos.
- *Porcentaje verificable:* **no determinable**. *Nivel orientativo:* **Medio**.

**Preguntas de defensa**

1. ¿Por qué `existsPolicyNum` recibe `excludeId`?
2. ¿Cómo permitiría que un asegurado tenga varias pólizas?
3. ¿Para qué sirven `DEFAULT_POLICY_YEARS` y `MIN_PREMIUM`?

*Ejercicio:* impedir pólizas cuyo inicio sea anterior a hoy.

---

## 6. Módulos sin asignar (24, 25 y 26)

| N.º | Módulo | Prefijo | Estado |
|---:|---|---|---|
| 24 | Autonomía de vehículos | `veh_` | **Sin cambios** respecto a la base (`git diff f973fac HEAD -- Veh*` vacío). Stub con datos sin persistir y textos en español. |
| 25 | Órdenes de producción | `prod_` | **Sin cambios.** El stub tiene la advertencia "Condition is always 'false'" ([ProdCrudActivity.kt:145](app/src/main/java/cr/ac/utn/examenI/ProdCrudActivity.kt#L145)). |
| 26 | Calidad del agua | `wat_` | **Sin cambios.** Misma advertencia ([WatCrudActivity.kt:127](app/src/main/java/cr/ac/utn/examenI/WatCrudActivity.kt#L127)). |

No hay estudiante a quien calificar. Como referencia, el stub base obtendría: E1 5, E2 5, E3 3, F1–F8 0 (funcionalidad ausente), B1–B4 0, B5 1 = **14/50**. **No se usa como nota.** El proyecto también trae un módulo `recy_` (Reciclaje) que no está en la tabla de asignaciones y sigue como stub.

---

## 7. Matriz consolidada de los 26 módulos

E2 y E3 se asignaron por instrucción del evaluador. **NV = 0 en todos los módulos**, así que la nota final se calcula.

| N.º | Prefijo | Estudiante | Branch | E (15) | F1 | F2 | F3 | F4 | F5 | F6 | F7 | F8 | **F (25)** | B1 | B2 | B3 | B4 | B5 | **B (10)** | **Total (50)** | IA (orient.) |
|---:|---|---|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---|
| 1 | `app_` | Vernon | Vernon | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 3.5 | 4 | **24.5** | 2.5 | 2 | 1.5 | 2 | 1 | **9** | **46.5** | Alto |
| 2 | `vac_` | Justin | justin | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 2 | 2 | 2 | 1 | **10** | **48** | Medio |
| 3 | `lic_` | Eliana | Eliana | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 3.5 | 4 | **24.5** | 3 | 2 | 1 | 1.5 | 1 | **8.5** | **46** | Bajo |
| 4 | `med_` | Luis Díaz | luis-diaz | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 1.5 | 1.5 | 1.5 | 1 | **8.5** | **46.5** | Medio |
| 5 | `cli_` | Minor | mgodoy\* | 13 | 3 | 3 | 3 | 3 | 2 | 1 | 2.5 | 3 | **20.5** | 3 | 1.5 | 1.5 | 2 | 1 | **9** | **42.5** | Bajo |
| 6 | `fli_` | Julián | julian | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 1.5 | 1.5 | 1.5 | 1 | **8.5** | **46.5** | Bajo–Medio |
| 7 | `rent_` | José | jose | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 2.5 | 4 | **23.5** | 3 | 1.5 | 1.5 | 2 | 1 | **9** | **45.5** | Bajo |
| 8 | `eve_` | Daniel | daniel | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 1.5 | 1.5 | 1.5 | 1 | **8.5** | **46.5** | Bajo |
| 9 | `pha_` | Ariana | ariana | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 1.5 | 1.5 | 0.5 | 1 | **7.5** | **45.5** | Bajo |
| 10 | `recru_` | Stacy | stacy | 13 | 3 | 3 | 3 | 3 | 2 | 1 | 4 | 3 | **22** | 2.5 | 1.5 | 1 | 0.5 | 1 | **6.5** | **41.5** | Bajo |
| 11 | `bid_` | Derian | derian | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 2.5 | 3.5 | **23** | 2.5 | 2 | 1.5 | 1 | 1 | **8** | **44** | Bajo |
| 12 | `sin_` | Josué | josue | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 3 | 3 | **23** | 1 | 1.5 | 0.5 | 1.5 | 1 | **5.5** | **41.5** | Bajo–Medio |
| 13 | `pay_` | Clarence | clarence | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 3.5 | 4 | **24.5** | 2.5 | 1.5 | 1 | 1.5 | 1 | **7.5** | **45** | Medio |
| 14 | `inv_` | Alison | alison | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 1.5 | 1.5 | 1.5 | 1 | **8.5** | **46.5** | Medio |
| 15 | `ship_` | Cristopher | cristopher | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 2 | 2 | 2 | 1 | **10** | **48** | Medio–Alto |
| 16 | `lib_` | Ana | ana | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 2.5 | 4 | **23.5** | 3 | 1.5 | 1.5 | 1.5 | 1 | **8.5** | **45** | Bajo |
| 17 | `exch_` | Angie | Angie | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 2.5 | 1.5 | 2 | 1.5 | 1 | **8.5** | **46.5** | Alto |
| 18 | `train_` | Siany | siany | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 3.5 | 4 | **24.5** | 3 | 1.5 | 1 | 1.5 | 1 | **8** | **45.5** | Bajo |
| 19 | `notif_` | Gerson | gerson | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 3.5 | 3.5 | **24** | 2.5 | 1 | 1.5 | 2 | 1 | **8** | **45** | Medio |
| 20 | `dash_` | Marcos | devMarcos | 13 | 3 | 3 | 1 | 3 | 3 | 2 | 3 | 4 | **22** | 3 | 1.5 | 0.5 | 1.5 | 1 | **7.5** | **42.5** | Bajo |
| 21 | `payen_` | Abdiel | abdiel | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 3.5 | 4 | **24.5** | 2.5 | 1.5 | 1 | 2 | 1 | **8** | **45.5** | Medio |
| 22 | `mark_` | Juan | juan | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 2.5 | 1.5 | 1.5 | 1.5 | 1 | **8** | **46** | Bajo–Medio |
| 23 | `ens_` | Wagner | wagner | 13 | 3 | 3 | 3 | 3 | 3 | 2 | 4 | 4 | **25** | 3 | 1.5 | 2 | 2 | 1 | **9.5** | **47.5** | Medio |
| 24 | `veh_` | *No asignado* | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | N/A | — |
| 25 | `prod_` | *No asignado* | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | N/A | — |
| 26 | `wat_` | *No asignado* | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | — | N/A | — |

\* `cli_`: no está integrado en `development`. Se evaluó en `origin/mgodoy`.

**Estadísticos (23 módulos calificados):** promedio **45.4**; mediana 45.5; máximo 48 (`vac_`, `ship_`); mínimo 41.5 (`recru_`, `sin_`).

**Acciones prioritarias del grupo**

1. Traducir los layouts heredados en español (17 módulos los conservan total o parcialmente) y usar solo los `R.string` existentes en los mensajes. Hay 8 módulos con `Toast` hardcodeados: `lic_`, `fli_`, `recru_`, `bid_`, `sin_`, `pay_`, `train_`, `dash_`.
2. Aplicar el prefijo a los IDs XML. Solo `app_`, `vac_`, `cli_`, `rent_`, `ship_`, `notif_`, `payen_` y `ens_` lo hicieron.
3. Usar `androidx.lifecycle.ViewModel` con instancia en lugar de `object` o `companion` estático. Solo `app_`, `vac_`, `lic_`, `bid_` y `ship_` lo hacen.
4. Corregir los defectos funcionales críticos: `dash_` F3, `recru_` F5/F6/F8, `sin_` F8, `cli_` integración y catálogo.

---

## 8. Resumen del análisis de uso de IA

Este análisis está **separado de la calificación de 50 puntos** y **no produce deducciones**.

1. **Porcentaje de uso de IA verificable:** **no determinable en ningún módulo**. No hay declaraciones de uso de IA, el repositorio no tiene trazabilidad de asistentes (sin metadatos, sin historial de prompts) y las descripciones de los PR no fueron accesibles. El porcentaje declarado es **0 % por ausencia de declaración**, no porque se haya demostrado que no hubo uso. Cualquier cifra distinta sería una estimación sin fundamento verificable (`analisis_uso_ia_proyecto_android.md`, §1 y §5).
2. **Nivel orientativo de indicadores** (Bajo, Medio o Alto): sirve solo para **priorizar la defensa técnica**.
   - **Alto:** `app_`, `exch_`
   - **Medio–Alto:** `ship_`
   - **Medio:** `vac_`, `med_`, `pay_`, `inv_`, `notif_`, `payen_`, `ens_`
   - **Bajo–Medio / Bajo:** el resto
3. **Indicadores transversales observados:**
   - 20 de 23 estudiantes entregaron el trabajo en **un solo commit** sustantivo (las excepciones son `vac_`, `fli_` y `rent_`), todos dentro de la ventana 14:31–17:04 del 21-11-2026 (sesión de examen). Esto justifica revisar la evolución, pero **no demuestra** uso de IA.
   - Comentarios explicativos casi idénticos entre `vac_` y `ship_` (alumnos distintos). Puede deberse a colaboración o a una fuente común.
   - Hay **inconsistencias entre la documentación y el código**: el `README.md` de `app_`, el comentario del IBAN en `pay_` y el `Debugging.md` vacío de `payen_`. Son las observaciones más útiles para la defensa.
   - **Evidencias de proceso a favor de la autoría:** commits incrementales en `vac_` (corrección razonada), `fli_` (corrección antes de implementar) y `rent_` (cuatro pasos).
4. **Evaluación de comprensión (rúbrica complementaria de 100 puntos):** **pendiente**. Solo puede aplicarse después de la defensa con las preguntas y ejercicios de cada módulo (sección 5).

---

## 9. Malas prácticas en archivos restringidos (propuestas sin aplicar)

Ningún estudiante documentó estas malas prácticas en el repositorio (los PR no se pudieron leer). Se proponen como mejora del proyecto base **sin modificar los archivos**:

| Archivo restringido | Mala práctica | Propuesta |
|---|---|---|
| `data/memory/MemoryManager.kt` | El archivo se llama `MemoryManager` pero declara `class MemoryDataManager`. Al ser una clase y no un singleton, cada instancia tiene su propia lista (causa de T1). | `object MemoryManager : IRepository`, o inyectar una única instancia |
| `MemoryManager.kt` | `getAll()` devuelve la `MutableList` interna, así que cualquiera puede modificarla. `update()` cambia el orden (`delete` + `add`). `add()` no impide IDs duplicados (raíz de RECRU-1 y CLI-3). | Devolver `toList()`, reemplazar por índice y rechazar IDs duplicados en `add` |
| `values*/strings.xml` | No hay recursos para las etiquetas de campos. Prohibir strings nuevos obliga a hardcodear en el layout. | Agregar recursos por prefijo o permitir strings nuevos con prefijo |
| `util/util.kt` | La clase `util` está en minúscula y es un `companion` de funciones (debería ser un `object`). `showProgressDialog` usa `padding` mágicos. | `object Util`, constantes con nombre |
| `domain/model/Person.kt` | `phone: Int` pierde ceros a la izquierda y no admite prefijos. `birthDate` toma `LocalDate.now()` por defecto. | `phone: String`, `birthDate: LocalDate?` |
| Layouts base y `menu/menu_list.xml` | Textos en español y IDs sin prefijo en los stubs. `menu_list.xml` está vacío, lo que facilitó el error de `recru_`. | Plantillas en inglés con IDs neutros, o dejar `menu_list` documentado |
| Raíz del repositorio | `.gradle/` e `.idea/` versionados (T5) | Agregarlos a `.gitignore` antes de crear las ramas |

---

*Informe generado con análisis estático del código y compilación real (`assembleDebug`). E2 y E3 se asignaron por instrucción del evaluador y no se probaron. La calificación de 50 puntos es independiente del análisis de autoría y uso de IA.*
