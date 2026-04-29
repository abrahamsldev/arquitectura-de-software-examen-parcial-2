package seccion_3.pregunta_3b.codigo;

public class RepositorioPrestamosMongoDB implements RepositorioPrestamos {

    @Override
    public void guardar(Prestamo prestamo) {
        System.out.println("Guardando préstamo en MongoDB: " + prestamo.getId());
    }

    @Override
    public Prestamo buscarPorId(String idPrestamo) {
        return null;
    }
}