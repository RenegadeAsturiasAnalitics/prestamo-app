
package renegade.asturias.analytics.prestamo;

import java.util.Map;

import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;

@Component
public class EvaluarPrestamoBpmnDmnCamundaWorker {

    @JobWorker(type = "evaluar-prestamo-v4")
    public Map<String, Object> evaluarPrestamo(ActivatedJob job) {

        // Recuperamos las variables del proceso
        Map<String, Object> variables = job.getVariablesAsMap();

        String nombre = (String) variables.get("nombreSolicitante");
        Number importe = (Number) variables.get("importe");
        Number plazo = (Number) variables.get("plazo");

        // Evaluamos el importe
        String resultado;

        if (importe.doubleValue() <= 15000) {
            resultado = "PREAPROBADO";
        } else {
            resultado = "REVISION_MANUAL";
        }

        // Mostramos los resultados
        System.out.println("==================================");
        System.out.println(">>> WORKER V4: Evaluando préstamo");
        System.out.println(">>> Solicitante: " + nombre);
        System.out.println(">>> Importe: " + importe);
        System.out.println(">>> Plazo: " + plazo + " meses");
        System.out.println(">>> Resultado: " + resultado);
        System.out.println("==================================");

        // Devolvemos el resultado a Camunda
        return Map.of("resultado", resultado);
    }
}
