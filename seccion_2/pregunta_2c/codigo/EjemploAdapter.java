package seccion_2.pregunta_2c.codigo;

public class EjemploAdapter {

    public static void main(String[] args) {
        CatalogoCETYSService servicioSOAP = new CatalogoCETYSService();

        CatalogoBiblioteca catalogo = new CatalogoCETYSAdapter(servicioSOAP);

        Libro libro = catalogo.buscarLibro("978-607-123-456-7");

        System.out.println(libro.getTitulo());
        System.out.println(libro.isDisponible());
    }
}