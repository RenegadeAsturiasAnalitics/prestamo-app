# prestamo-app

Aplicación **Spring Boot** (Java 25, Maven) conectada a **Camunda 8** para orquestar y evaluar solicitudes de préstamos mediante procesos **BPMN** y tablas de decisión **DMN**.

## 1. Módulos y paquetes

Proyecto Maven de módulo único (`prestamo-app` en `pom.xml`), con Spring Boot `4.2.0` y Java 25.

Paquetes en `src/main/java`:
- `renegade.asturias.analytics.prestamo`: paquete raíz con la aplicación principal, el controlador REST y los Job Workers de Camunda.
- `renegade.asturias.analytics.prestamo.dto`: paquete con los objetos de transferencia de datos (DTO).

Además, en la raíz del proyecto se encuentra la carpeta `bpmn/` con los modelos de procesos (`.bpmn`) y tablas de decisión (`.dmn`).

## 2. Clases principales

- `PrestamoAppApplication`: punto de entrada `@SpringBootApplication`.
- `PrestamoController`: `@RestController` con dos endpoints `GET`:
  - `/prestamos`: devuelve un texto de comprobación de estado.
  - `/prestamos/demo`: devuelve un `PrestamoDTO` de ejemplo (`"Juan García"`, `15000.0`, `48`).
- `PrestamoDTO`: DTO con `nombre`, `importe` y `plazoMeses`.

## 3. Integración con Camunda 8

- **Dependencia**: `io.camunda:camunda-spring-boot-starter:8.9.0` en `pom.xml`.
- **Configuración** (`src/main/resources/application.properties`):
  - `server.port=8081`
  - `camunda.client.grpc-address=http://localhost:26500`
  - `camunda.client.rest-address=http://localhost:8080`
  - `camunda.client.auth.method=none`
- **Patrón**: cada worker es un `@Component` de Spring con un método anotado con `@JobWorker(type = "...")`. La aplicación actúa como contenedor de Job Workers que escuchan tareas activadas por Camunda 8, leen variables con `ActivatedJob.getVariablesAsMap()` y, en los workers avanzados, devuelven un `Map<String, Object>` con nuevas variables para el proceso.

## 4. Workers

| Worker | Job Type (`@JobWorker`) | Función |
| :--- | :--- | :--- |
| `EvaluarPrestamoWorker` | `evaluar-prestamo` | Versión inicial: imprime un mensaje en consola indicando que se está evaluando una solicitud. |
| `EvaluarPrestamoV2Worker` | `evaluar-prestamo-v2` | Recibe `ActivatedJob` e imprime `job.getKey()` y `job.getProcessInstanceKey()`. |
| `EvaluarPrestamoV3Worker` | `evaluar-prestamo-v3` | Lee `nombreSolicitante`, `importe` y `plazo`; evalúa si `importe <= 15000` (`PREAPROBADO` o `REVISION_MANUAL`) y lo muestra por consola sin devolver variables. |
| `EvaluarPrestamoV4Worker` | `evaluar-prestamo-v4` | Igual que V3, pero devuelve `Map.of("resultado", resultado)` a Camunda. |
| `EvaluarPrestamoBpmnDmnCamundaWorker` | `evaluar-prestamo-v4` | Misma implementación y `type = "evaluar-prestamo-v4"` que `EvaluarPrestamoV4Worker`. |
| `CalcularPrestamoFullWorker` | `calcular-prestamo-full` | Lee `importe` y `plazo`, aplica un interés anual fijo del `5.2%`, calcula la `cuotaMensual` con el sistema francés de amortización (redondeada a 2 decimales) y devuelve `cuotaMensual` y `tipoInteresAplicado`. |
| `RegistrarEvaluacionFullWorker` | `registrar-evaluacion-full` | Paso final del flujo completo: recupera `nombreSolicitante`, `importe`, `cuotaMensual`, `evaluacionRiesgo` y `tipoInteresAplicado`, simula el registro por consola y devuelve `estadoRegistroEvaluacion = "REGISTRADO"`. |
