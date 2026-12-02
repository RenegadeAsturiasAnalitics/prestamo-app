
package renegade.asturias.analytics.prestamo.dto;

public class PrestamoDTO {

    private String nombre;
    private double importe;
    private int plazoMeses;

    public PrestamoDTO() {
    }

    public PrestamoDTO(String nombre, double importe, int plazoMeses) {
        this.nombre = nombre;
        this.importe = importe;
        this.plazoMeses = plazoMeses;
    }

    public String getNombre() {
        return nombre;
    }

    public double getImporte() {
        return importe;
    }

    public int getPlazoMeses() {
        return plazoMeses;
    }
}

