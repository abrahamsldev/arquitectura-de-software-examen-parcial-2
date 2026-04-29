package seccion_3.pregunta_3b.codigo;

import java.util.Date;

public class RegistrarPrestamoRequest {

    private final String idEstudiante;
    private final String isbn;
    private final Date fechaDevolucion;
    private final double montoFianza;

    public RegistrarPrestamoRequest(
            String idEstudiante,
            String isbn,
            Date fechaDevolucion,
            double montoFianza
    ) {
        this.idEstudiante = idEstudiante;
        this.isbn = isbn;
        this.fechaDevolucion = new Date(fechaDevolucion.getTime());
        this.montoFianza = montoFianza;
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public String getIsbn() {
        return isbn;
    }

    public Date getFechaDevolucion() {
        return new Date(fechaDevolucion.getTime());
    }

    public double getMontoFianza() {
        return montoFianza;
    }
}