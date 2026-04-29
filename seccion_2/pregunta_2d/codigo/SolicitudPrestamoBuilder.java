package seccion_2.pregunta_2d.codigo;

import java.util.Date;

public class SolicitudPrestamoBuilder {

    private Estudiante estudiante;
    private Libro libro;
    private Date fechaDevolucion;

    private String notasEspeciales = null;
    private boolean renovacionAutomatica = false;
    private int numRenovaciones = 1;

    public SolicitudPrestamoBuilder conEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
        return this;
    }

    public SolicitudPrestamoBuilder conLibro(Libro libro) {
        this.libro = libro;
        return this;
    }

    public SolicitudPrestamoBuilder conFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
        return this;
    }

    public SolicitudPrestamoBuilder conNotasEspeciales(String notasEspeciales) {
        this.notasEspeciales = notasEspeciales;
        return this;
    }

    public SolicitudPrestamoBuilder conRenovacionAutomatica(boolean renovacionAutomatica) {
        this.renovacionAutomatica = renovacionAutomatica;
        return this;
    }

    public SolicitudPrestamoBuilder conNumRenovaciones(int numRenovaciones) {
        if (numRenovaciones < 0) {
            throw new IllegalArgumentException("El número de renovaciones no puede ser negativo.");
        }

        this.numRenovaciones = numRenovaciones;
        return this;
    }

    public SolicitudPrestamo construir() {
        validarCamposObligatorios();

        return new SolicitudPrestamo(
                estudiante,
                libro,
                fechaDevolucion,
                notasEspeciales,
                renovacionAutomatica,
                numRenovaciones
        );
    }

    private void validarCamposObligatorios() {
        if (estudiante == null) {
            throw new IllegalStateException("El estudiante es obligatorio.");
        }

        if (libro == null) {
            throw new IllegalStateException("El libro es obligatorio.");
        }

        if (fechaDevolucion == null) {
            throw new IllegalStateException("La fecha de devolución es obligatoria.");
        }
    }
}
