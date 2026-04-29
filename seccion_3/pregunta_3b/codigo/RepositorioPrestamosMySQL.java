package seccion_3.pregunta_3b.codigo;

public class RepositorioPrestamosMySQL implements RepositorioPrestamos {

    @Override
    public void guardar(Prestamo prestamo) {
        // Aquí iría código JDBC, JPA o Spring Data.
        System.out.println("Guardando préstamo en MySQL: " + prestamo.getId());
    }

    @Override
    public Prestamo buscarPorId(String idPrestamo) {
        // Simulación.
        return null;
    }
}