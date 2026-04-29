package seccion_3.pregunta_3b.codigo;

import java.util.Date;
import java.util.UUID;

public class Prestamo {

    private final String id;
    private final String idEstudiante;
    private final String isbn;
    private final Date fechaDevolucion;

    public Prestamo(String idEstudiante, String isbn, Date fechaDevolucion) {
        this.id = UUID.randomUUID().toString();
        this.idEstudiante = idEstudiante;
        this.isbn = isbn;
        this.fechaDevolucion = new Date(fechaDevolucion.getTime());
    }

    public String getId() {
        return id;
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
}