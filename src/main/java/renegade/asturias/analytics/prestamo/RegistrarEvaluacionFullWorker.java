
package renegade.asturias.analytics.prestamo;

import java.util.Map;

import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;

@Component
public class RegistrarEvaluacionFullWorker {

    @JobWorker(type = "registrar-evaluacion-full")
    public Map<String, Object> registrarEvaluacion(ActivatedJob job) {

        // =====================================================
        // 1. RECUPERAR LAS VARIABLES DEL PROCESO
        // =====================================================
        // Recibimos tanto los datos originales como los
        // resultados calculados por los pasos anteriores.

        Map<String, Object> variables = job.getVariablesAsMap();

        String nombre = (String) variables.get("nombreSolicitante");
        Number importe = (Number) variables.get("importe");
        Number cuotaMensual = (Number) variables.get("cuotaMensual");
        String evaluacionRiesgo = (String) variables.get("evaluacionRiesgo");
        Number tipoInteres = (Number) variables.get("tipoInteresAplicado");

        // =====================================================
        // 2. SIMULAR EL REGISTRO DE LA EVALUACIÓN
        // =====================================================
        // En una aplicación real aquí podríamos guardar los
        // resultados en Oracle mediante JDBC o llamar a otro
        // sistema bancario mediante una API REST.

        System.out.println("==================================");
        System.out.println(">>> WORKER FULL: Registrar evaluación");
        System.out.println(">>> Solicitante: " + nombre);
        System.out.println(">>> Importe: " + importe);
        System.out.println(">>> Tipo interés: " + tipoInteres + "%");
        System.out.println(">>> Cuota mensual: " + cuotaMensual);
        System.out.println(">>> Riesgo: " + evaluacionRiesgo);
        System.out.println(">>> Registro realizado correctamente");
        System.out.println("==================================");

        // =====================================================
        // 3. DEVOLVER EL RESULTADO A CAMUNDA
        // =====================================================
        // Camunda conserva también el estado del registro
        // como variable del proceso.

        return Map.of("estadoRegistroEvaluacion", "REGISTRADO"
        );
    }
}
