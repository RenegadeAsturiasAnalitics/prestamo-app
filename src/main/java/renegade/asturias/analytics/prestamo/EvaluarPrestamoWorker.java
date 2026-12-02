package renegade.asturias.analytics.prestamo;

import org.springframework.stereotype.Component;
import io.camunda.client.annotation.JobWorker;

@Component
public class EvaluarPrestamoWorker {

    @JobWorker(type = "evaluar-prestamo")
    public void evaluarPrestamo() {

        System.out.println(
            ">>> Estamos evaluando una solicitud de préstamo"
        );
    }
}
