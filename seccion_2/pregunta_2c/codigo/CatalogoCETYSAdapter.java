package seccion_2.pregunta_2c.codigo;

public class CatalogoCETYSAdapter implements CatalogoBiblioteca {

    private final CatalogoCETYSService catalogoCETYSService;

    public CatalogoCETYSAdapter(CatalogoCETYSService catalogoCETYSService) {
        this.catalogoCETYSService = catalogoCETYSService;
    }

    @Override
    public Libro buscarLibro(String isbn) {
        ResultadoSOAP resultado = catalogoCETYSService.consultarObra(isbn, "XML");

        return convertirResultadoALibro(resultado);
    }

    private Libro convertirResultadoALibro(ResultadoSOAP resultado) {
        boolean disponible = "DISPONIBLE".equalsIgnoreCase(resultado.getEstado());

        return new Libro(
                resultado.getCodigo(),
                resultado.getNombreObra(),
                resultado.getAutorPrincipal(),
                disponible
        );
    }
}