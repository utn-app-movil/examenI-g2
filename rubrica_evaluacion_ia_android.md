# Rúbrica detallada para evaluar módulos Android mediante IA

**Puntaje máximo: 50 puntos**  
**Ámbito:** 26 funcionalidades CRUD desarrolladas en un mismo proyecto Android.  
**Propósito:** Evaluación reproducible, basada en evidencias, por módulo y estudiante.

## 1. Objetivos de la evaluación mediante IA

La IA debe:

1. Analizar el código fuente de cada módulo: Activities, ViewModels, entidades, layouts, recursos y dependencias.
2. Verificar los requerimientos particulares del escenario asignado.
3. Identificar errores funcionales, de arquitectura y de integración.
4. Asignar puntos utilizando indicadores y escalas definidos previamente.
5. Justificar cada deducción con evidencia verificable: archivo, clase, método, línea o prueba.
6. Diferenciar lo comprobable mediante **análisis estático** de aquello que requiere **compilación, instalación, ejecución o pruebas dinámicas**.

> **Regla central:** la presencia de un método no demuestra que la funcionalidad opere correctamente. No se deben inventar resultados de pruebas ni asignar como confirmados puntos sin evidencia.

## 2. Rúbrica general (50 puntos)

| Criterio | Indicadores | Máximo |
|---|---|---:|
| Ejecución | E1 Compilación, E2 Instalación, E3 Ejecución | 15 |
| Funcionalidad | F1 Crear, F2 Consultar, F3 Actualizar, F4 Eliminar, F5 Duplicados, F6 Menú, F7 Validaciones, F8 Integración y consistencia | 25 |
| Buenas prácticas | B1 POO/herencia, B2 Arquitectura, B3 Hardcoding, B4 Nombres/prefijos, B5 Archivos restringidos | 10 |
| **Total** | **16 indicadores** | **50** |

## 3. Ejecución del proyecto (15 puntos)

| Código | Indicador | Máximo | Evidencia |
|---|---|---:|---|
| E1 | Compilación | 5 | Resultado de Gradle/build, errores de compilación. |
| E2 | Instalación | 5 | Instalación del APK en emulador o dispositivo. |
| E3 | Ejecución | 5 | Apertura y uso del módulo, logs y ausencia de fallos críticos. |

### E1. Compilación (5 puntos)

- **5:** Compila sin errores.
- **3:** Compila después de ajustes menores de configuración, sin cambios en la lógica del módulo.
- **0:** No compila.
- **NV:** No se ejecutó una compilación ni existe evidencia confiable.

### E2. Instalación (5 puntos)

- **5:** Se instala correctamente.
- **3:** Se instala después de ajustes menores de configuración.
- **0:** No se instala.
- **NV:** No se probó la instalación ni existe evidencia confiable.

### E3. Ejecución (5 puntos)

- **5:** El módulo abre y funciona sin errores críticos en las rutas probadas.
- **3:** Presenta problemas menores que no bloquean el uso principal.
- **0:** No abre o falla de forma crítica.
- **NV:** No se ejecutó el módulo ni existe evidencia confiable.

**Precaución:** Un fallo del proyecto completo no debe atribuirse automáticamente a los 26 estudiantes. Identificar el cambio responsable mediante historial Git, logs o comparación con la base.

## 4. Funcionalidad desarrollada (25 puntos)

| Código | Indicador | Máximo |
|---|---|---:|
| F1 | Crear registros | 3 |
| F2 | Consultar/listar registros | 3 |
| F3 | Actualizar registros | 3 |
| F4 | Eliminar registros | 3 |
| F5 | Control de duplicados | 3 |
| F6 | Menú y navegación | 2 |
| F7 | Validaciones específicas del escenario | 4 |
| F8 | Integración y consistencia de datos | 4 |
| **Total** | | **25** |

### F1. Crear registros (3 puntos)

Comprobar que el formulario captura los campos requeridos, valida antes de guardar, utiliza el ViewModel y almacena datos recuperables mediante `MemoryManager`.

### F2. Consultar registros (3 puntos)

Comprobar que existe consulta/listado de registros, se muestran los valores almacenados y la interfaz refleja los cambios.

### F3. Actualizar registros (3 puntos)

Comprobar selección de registro existente, precarga de datos, edición, revalidación y persistencia de los cambios sin crear un registro adicional.

### F4. Eliminar registros (3 puntos)

Comprobar que se elimina el registro seleccionado, no otros registros, y que el listado y el almacenamiento quedan consistentes.

### F5. Control de duplicados (3 puntos)

Comprobar la regla de unicidad aplicable al escenario antes de guardar y durante actualizaciones; el registro actual no debe rechazarse como duplicado de sí mismo.

Ejemplos: cédula jurídica única (clientes); asiento único por evento (eventos); persona y empresa únicas (reclutamiento); número de póliza único (pólizas); persona, mes y año únicos (dashboard); número de contenedor único (naviera).

**Nota:** Si el escenario no define unicidad específica, no inventar una regla. Evaluar la prevención general de duplicados establecida en las instrucciones, indicando claramente su alcance.

### F6. Menú y navegación (2 puntos)

Comprobar que se puede acceder al módulo desde el menú provisto, navegar correctamente y acceder a las operaciones CRUD, sin alterar archivos restringidos.

### F7. Validaciones específicas (4 puntos)

Construir una **subrúbrica de 4 puntos por escenario** antes de revisar el código. Debe cubrir las reglas particulares y los controles de selección requeridos. No evaluar reglas de otro módulo.

**Ejemplo: Citas médicas (`app_`)**

| Subcriterio | Puntos |
|---|---:|
| Fecha posterior a la actual | 1 |
| Hora posterior al momento actual considerando la fecha | 1 |
| Especialidad seleccionada del catálogo | 1 |
| Campos obligatorios completos y válidos | 1 |

**Ejemplo: Reclutamiento (`recru_`)**

| Subcriterio | Puntos |
|---|---:|
| Evita duplicar persona y empresa | 1 |
| Fecha y hora no futuras | 1 |
| Permite multiselección de roles | 1 |
| Campos obligatorios completos y válidos | 1 |

Cuando una validación se relacione también con F5, puntuar aspectos distintos: F5 evalúa la protección de unicidad en las operaciones y F7 el cumplimiento de la regla particular, evitando deducciones duplicadas por el mismo defecto.

### F8. Integración y consistencia (4 puntos)

| Subcriterio | Puntos |
|---|---:|
| Comunicación correcta Activity ↔ ViewModel | 1 |
| Uso correcto de `MemoryManager` | 1 |
| Consistencia de datos durante CRUD | 1 |
| Actualización correcta de la interfaz tras los cambios | 1 |

### Escala para F1–F5 (3 puntos cada uno)

- **3:** Implementación completa y evidencia suficiente.
- **2:** Funciona con deficiencias menores.
- **1:** Implementación parcial o con defectos importantes.
- **0:** Ausente o incumplimiento demostrado.
- **NV:** No se dispone de evidencia para verificarlo.

Para F6, F7 y F8, otorgar los puntos de sus subcriterios comprobados, incluyendo puntos parciales cuando la evidencia lo justifique.

## 5. Buenas prácticas de programación (10 puntos)

| Código | Indicador | Máximo | Aspectos a revisar |
|---|---|---:|---|
| B1 | Herencia y POO | 3 | Entidades heredan de `Identifier`; responsabilidades claras; reutilización y encapsulación. |
| B2 | Arquitectura | 2 | Activity centrada en UI, ViewModel gestiona estado/lógica y utiliza `MemoryManager`. |
| B3 | Hardcoding | 2 | Textos visibles mediante `string` existentes; sin nuevos strings ni literales UI hardcoded. |
| B4 | Convenciones | 2 | Nombres en inglés y prefijos correctos para clases y objetos XML. |
| B5 | Archivos restringidos | 1 | Sin cambios prohibidos respecto al proyecto base. |
| **Total** | | **10** | |

### B1. Herencia y POO (3 puntos)

- **1:** Entidades heredan correctamente de `Identifier`.
- **1:** Clases con responsabilidades y encapsulación adecuadas.
- **1:** Reutilización razonable, sin duplicación innecesaria.

### B2. Arquitectura (2 puntos)

- **1:** Separación adecuada entre Activity y ViewModel.
- **1:** ViewModel utiliza `MemoryManager` de acuerdo con la arquitectura base.

### B3. Hardcoding (2 puntos)

- **1:** Textos visibles en pantalla usan recursos `string` existentes y están en inglés.
- **1:** No se agregan nuevos `strings` ni se introducen valores arbitrarios donde deben aplicarse constantes o reglas de negocio.

### B4. Convenciones (2 puntos)

- **1:** Clases, métodos, variables y objetos nombrados en inglés.
- **1:** Prefijo asignado aplicado consistentemente en Activities, clases e identificadores XML.

### B5. Archivos restringidos (1 punto)

Comparar con el proyecto base y verificar que no se modificaron: `AndroidManifest.xml`, `MainActivity`, recursos `strings`, menú, `util`, `Person`, `Identifier`, `IRepository` ni `MemoryManager`.

> Sin proyecto base o historial Git, registrar B5 como **NV**, no asumir cumplimiento.

## 6. Reglas obligatorias para la IA

1. **Evaluación individual:** identificar cada módulo por prefijo y revisar sus dependencias compartidas pertinentes.
2. **No asumir funcionamiento:** un método presente no demuestra que su flujo sea correcto.
3. **Evidencia para deducciones:** indicar archivo, clase/método, línea cuando exista y comportamiento incumplido.
4. **No duplicar penalizaciones:** separar causas e impactos independientes.
5. **Estados:** `Cumple`, `Cumple parcialmente`, `No cumple`, `No verificado (NV)`.
6. **Puntajes pendientes:** NV no equivale a cero; mostrar puntos confirmados y puntos por verificar.
7. **Atribución justa:** distinguir defectos del módulo de defectos heredados o causados por otro módulo.
8. **Restricciones:** comprobar cambios prohibidos mediante `git diff` o comparación con la base.
9. **Reglas particulares:** aplicar las validaciones documentadas para cada escenario, sin inventar requisitos.
10. **Trazabilidad:** vincular cada descuento con un indicador y una evidencia; distinguir observaciones de defectos demostrados.

## 7. Análisis estático frente a pruebas dinámicas

| Revisión | Análisis estático | Ejecución/prueba dinámica |
|---|---|---|
| Estructura de clases, herencia, nombres, prefijos | Sí | No necesaria |
| Uso de recursos `string` y hardcoding | Sí | Opcional |
| Modificaciones a archivos restringidos | Sí, con base/diff | No necesaria |
| Existencia y lógica de validaciones | Sí, parcialmente | Recomendada para casos límite |
| CRUD completo y actualización de UI | Parcial | Sí, para confirmar funcionamiento |
| Compilación Gradle | No | Sí |
| Instalación APK | No | Sí |
| Apertura y uso del módulo | No | Sí |
| Persistencia y consistencia observadas | Parcial | Sí |

## 8. Formato obligatorio de informe por módulo

**Identificación:** Estudiante, funcionalidad, prefijo, branch, commit evaluado y fecha.

| Indicador | Máximo | Obtenido | Estado | Evidencia |
|---|---:|---:|---|---|
| E1 | 5 | NV | No verificado | |
| E2 | 5 | NV | No verificado | |
| E3 | 5 | NV | No verificado | |
| F1 | 3 | NV | No verificado | |
| F2 | 3 | NV | No verificado | |
| F3 | 3 | NV | No verificado | |
| F4 | 3 | NV | No verificado | |
| F5 | 3 | NV | No verificado | |
| F6 | 2 | NV | No verificado | |
| F7 | 4 | NV | No verificado | |
| F8 | 4 | NV | No verificado | |
| B1 | 3 | NV | No verificado | |
| B2 | 2 | NV | No verificado | |
| B3 | 2 | NV | No verificado | |
| B4 | 2 | NV | No verificado | |
| B5 | 1 | NV | No verificado | |
| **Total** | **50** | **Pendiente** | | |

**Por cada hallazgo:**

- Identificador y severidad (crítica, alta, media o baja).
- Indicador afectado y requisito incumplido.
- Archivo, método, línea o prueba que demuestra el problema.
- Comportamiento esperado frente al observado.
- Puntos descontados y justificación.
- Recomendación concreta de corrección.

**Resumen:**

- Puntos confirmados: suma de indicadores verificados.
- Puntos pendientes: suma de máximos de indicadores NV.
- Máximo posible pendiente de resolución: puntos confirmados + puntos pendientes.
- **Nota final sobre 50:** solo cuando no existan indicadores NV; de otro modo, **pendiente**.
- Fortalezas, debilidades y acciones prioritarias.

## 9. Procedimiento recomendado

1. Obtener proyecto base, proyecto final, asignaciones y requisitos por módulo.
2. Obtener branches, commits o diffs para atribuir cambios.
3. Revisar la estructura y construir un inventario de archivos por prefijo.
4. Ejecutar compilación general y atribuir fallos a cambios concretos.
5. Evaluar cada módulo mediante análisis estático y subrúbrica específica.
6. Instalar y probar CRUD, navegación, validaciones y casos límite en emulador/dispositivo.
7. Consolidar hallazgos con evidencias y evitar doble penalización.
8. Generar un informe individual y una matriz de resultados de los 26 estudiantes.

## 10. Prompt reutilizable para la IA evaluadora

> Actúa como profesor universitario y revisor senior de Android (Kotlin, MVVM y POO). Analiza el proyecto completo y evalúa individualmente sus 26 módulos según el documento de asignaciones y esta rúbrica de 50 puntos. Identifica cada módulo por prefijo, estudiante y branch. Revisa Activities, ViewModels, entidades, layouts, recursos y dependencias. Aplica los indicadores E1–E3, F1–F8 y B1–B5 con sus máximos exactos. Verifica las reglas específicas de cada escenario y los archivos restringidos contra el proyecto base. No inventes resultados de compilación, instalación o ejecución. Marca como NV todo indicador sin evidencia suficiente, sin convertir NV en cero. Para cada deducción, cita archivo, método/línea o prueba, explica el defecto y recomienda una corrección. Evita penalizar dos veces el mismo problema y atribuye correctamente los fallos compartidos. Entrega una tabla por estudiante con máximo, obtenido, estado y evidencia; separa puntos confirmados de pendientes. Calcula nota final sobre 50 solo si todos los indicadores están verificados. Finaliza con una matriz consolidada de los 26 estudiantes.

---

**Nota de aplicación:** Esta es una propuesta de operacionalización de la rúbrica original. Debe comunicarse a los estudiantes antes de usarla como criterio oficial de calificación.
