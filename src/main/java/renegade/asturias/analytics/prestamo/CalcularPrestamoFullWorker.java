
package renegade.asturias.analytics.prestamo;

import java.util.Map;

import org.springframework.stereotype.Component;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;

@Component
public class CalcularPrestamoFullWorker {

    @JobWorker(type = "calcular-prestamo-full")
    public Map<String, Object> calcularPrestamo(ActivatedJob job) {

        // =====================================================
        // 1. RECUPERAR LOS DATOS DE LA SOLICITUD DESDE CAMUNDA
        // =====================================================
        // Camunda mantiene las variables del proceso.
        // El Worker las recupera para realizar el cálculo.

        Map<String, Object> variables = job.getVariablesAsMap();

        Number importe = (Number) variables.get("importe");
        Number plazo = (Number) variables.get("plazo");

        double capital = importe.doubleValue();
        int meses = plazo.intValue();

        // =====================================================
        // 2. DEFINIR EL TIPO DE INTERÉS
        // =====================================================
        // Para este ejercicio utilizamos un interés anual fijo
        // del 5,2 %. En un sistema real podría venir de una
        // configuración, una base de datos o un servicio externo.

        double interesAnual = 5.2;

        // Convertimos el interés anual porcentual a interés
        // mensual decimal.
        double interesMensual = (interesAnual / 100) / 12;

        // =====================================================
        // 3. CALCULAR LA CUOTA MENSUAL
        // =====================================================
        // Utilizamos el sistema francés de amortización:
        // cuotas mensuales constantes durante toda la vida
        // del préstamo.

        double cuotaMensual;

        if (interesMensual == 0) {

            cuotaMensual = capital / meses;

        } else {

            double factor = Math.pow(1 + interesMensual, meses);

            cuotaMensual = capital
                    * (interesMensual * factor)
                    / (factor - 1);
        }

        // Redondeamos la cuota a dos decimales.
        cuotaMensual = Math.round(cuotaMensual * 100.0) / 100.0;

        // =====================================================
        // 4. MOSTRAR EL RESULTADO
        // =====================================================
        // Estos mensajes aparecerán en la consola de STS.
        // Nos ayudan a comprobar qué ha calculado el Worker.

        System.out.println("==================================");
        System.out.println(">>> WORKER FULL: Calcular préstamo");
        System.out.println(">>> Importe: " + capital);
        System.out.println(">>> Plazo: " + meses + " meses");
        System.out.println(">>> Interés anual: " + interesAnual + "%");
        System.out.println(">>> Cuota mensual: " + cuotaMensual);
        System.out.println("==================================");

        // =====================================================
        // 5. DEVOLVER EL RESULTADO A CAMUNDA
        // =====================================================
        // Camunda conservará cuotaMensual como variable
        // del proceso BPMN.
        //
        // La siguiente tarea, nuestra decisión DMN, podrá
        // utilizarla como una de sus entradas.
        
        return Map.of(
                "cuotaMensual", cuotaMensual,
                "tipoInteresAplicado", interesAnual
        );
    }
}

