package renegade.asturias.analytics.prestamo;

import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;

@Component
public class EvaluarPrestamoV2Worker {

    @JobWorker(type = "evaluar-prestamo-v2")
    public void evaluarPrestamo(ActivatedJob job) {

        System.out.println("==================================");
        System.out.println(">>> WORKER V2: Evaluando préstamo");
        System.out.println(">>> Job Key: " + job.getKey());
        System.out.println(">>> Process Instance: " + job.getProcessInstanceKey());
        System.out.println("==================================");

    }
}
