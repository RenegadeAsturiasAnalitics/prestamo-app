package renegade.asturias.analytics.prestamo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import renegade.asturias.analytics.prestamo.dto.PrestamoDTO;

@RestController
public class PrestamoController {

    @GetMapping("/prestamos")
    public String consultarPrestamos() {
        return "API de préstamos funcionando correctamente";
    }

    @GetMapping("/prestamos/demo")
    public PrestamoDTO consultarPrestamoDemo() {

        return new PrestamoDTO(
            "Juan García",
            15000.0,
            48
        );
    }

}