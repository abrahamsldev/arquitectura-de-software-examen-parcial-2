El sistema interno espera esta interfaz:
buscarLibro(isbn: String): Libro
Pero el Catálogo CETYS expone:
consultarObra(codigoCETYS: String, formato: String): ResultadoSOAP

El Adapter traduce la interfaz externa SOAP al contrato interno del sistema.