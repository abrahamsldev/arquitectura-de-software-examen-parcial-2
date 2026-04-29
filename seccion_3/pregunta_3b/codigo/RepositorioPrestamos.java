package seccion_3.pregunta_3b.codigo;

public interface RepositorioPrestamos {
    void guardar(Prestamo prestamo);
    Prestamo buscarPorId(String idPrestamo);
}