package seccion_2.pregunta_2d.codigo;

import java.util.Date;

public final class SolicitudPrestamo {

    private final Estudiante estudiante;
    private final Libro libro;
    private final Date fechaDevolucion;
    private final String notasEspeciales;
    private final boolean renovacionAutomatica;
    private final int numRenovaciones;

    SolicitudPrestamo(
            Estudiante estudiante,
            Libro libro,
            Date fechaDevolucion,
            String notasEspeciales,
            boolean renovacionAutomatica,
            int numRenovaciones
    ) {
        this.estudiante = estudiante;
        this.libro = libro;
        this.fechaDevolucion = new Date(fechaDevolucion.getTime());
        this.notasEspeciales = notasEspeciales;
        this.renovacionAutomatica = renovacionAutomatica;
        this.numRenovaciones = numRenovaciones;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Libro getLibro() {
        return libro;
    }

    public Date getFechaDevolucion() {
        return new Date(fechaDevolucion.getTime());
    }

    public String getNotasEspeciales() {
        return notasEspeciales;
    }

    public boolean isRenovacionAutomatica() {
        return renovacionAutomatica;
    }

    public int getNumRenovaciones() {
        return numRenovaciones;
    }
}