package seccion_2.pregunta_2d.codigo;

import java.util.Date;

public class EjemploBuilder {

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("A001", "María López");

        Libro libro = new Libro(
                "978-607-123-456-7",
                "Ingeniería de Software",
                "Ian Sommerville",
                true
        );

        Date fechaDevolucion = new Date();

        SolicitudPrestamo solicitudBasica = new SolicitudPrestamoBuilder()
                .conEstudiante(estudiante)
                .conLibro(libro)
                .conFechaDevolucion(fechaDevolucion)
                .construir();

        SolicitudPrestamo solicitudConNotas = new SolicitudPrestamoBuilder()
                .conEstudiante(estudiante)
                .conLibro(libro)
                .conFechaDevolucion(fechaDevolucion)
                .conNotasEspeciales("El estudiante requiere el libro para proyecto final.")
                .construir();

        SolicitudPrestamo solicitudConRenovacion = new SolicitudPrestamoBuilder()
                .conEstudiante(estudiante)
                .conLibro(libro)
                .conFechaDevolucion(fechaDevolucion)
                .conRenovacionAutomatica(true)
                .conNumRenovaciones(3)
                .construir();

        System.out.println(solicitudBasica.getLibro().getTitulo());
        System.out.println(solicitudConNotas.getNotasEspeciales());
        System.out.println(solicitudConRenovacion.getNumRenovaciones());
    }
}
