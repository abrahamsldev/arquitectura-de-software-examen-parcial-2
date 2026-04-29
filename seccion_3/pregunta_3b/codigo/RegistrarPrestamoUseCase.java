package seccion_3.pregunta_3b.codigo;

public class RegistrarPrestamoUseCase {

    private final RepositorioPrestamos repositorioPrestamos;
    private final CatalogoBiblioteca catalogoBiblioteca;
    private final ServicioPagos servicioPagos;
    private final ServicioDirectorio servicioDirectorio;
    private final AuditoriaLogger auditoriaLogger;

    public RegistrarPrestamoUseCase(
            RepositorioPrestamos repositorioPrestamos,
            CatalogoBiblioteca catalogoBiblioteca,
            ServicioPagos servicioPagos,
            ServicioDirectorio servicioDirectorio,
            AuditoriaLogger auditoriaLogger
    ) {
        this.repositorioPrestamos = repositorioPrestamos;
        this.catalogoBiblioteca = catalogoBiblioteca;
        this.servicioPagos = servicioPagos;
        this.servicioDirectorio = servicioDirectorio;
        this.auditoriaLogger = auditoriaLogger;
    }

    public Prestamo ejecutar(RegistrarPrestamoRequest request) {
        Usuario usuario = servicioDirectorio.obtenerUsuarioPorId(request.getIdEstudiante());

        if (usuario == null) {
            throw new IllegalStateException("El estudiante no existe en el directorio institucional.");
        }

        if (!usuario.puedeSolicitarPrestamo()) {
            throw new IllegalStateException("El usuario no puede solicitar préstamos.");
        }

        Libro libro = catalogoBiblioteca.buscarLibro(request.getIsbn());

        if (libro == null) {
            throw new IllegalStateException("El libro no existe en el catálogo.");
        }

        if (!libro.isDisponible()) {
            throw new IllegalStateException("El libro no está disponible.");
        }

        boolean pagoExitoso = servicioPagos.cobrarFianza(
                request.getIdEstudiante(),
                request.getMontoFianza()
        );

        if (!pagoExitoso) {
            throw new IllegalStateException("No fue posible cobrar la fianza.");
        }

        Prestamo prestamo = new Prestamo(
                request.getIdEstudiante(),
                request.getIsbn(),
                request.getFechaDevolucion()
        );

        repositorioPrestamos.guardar(prestamo);

        auditoriaLogger.registrar(
                "Préstamo registrado con ID: " + prestamo.getId(),
                request.getIdEstudiante()
        );

        return prestamo;
    }
}