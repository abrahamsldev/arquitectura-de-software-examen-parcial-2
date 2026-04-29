Si mañana CETYS cambia de proveedor de catálogo y el nuevo proveedor tiene otra interfaz completamente diferente, no habría que modificar el caso de uso RegistrarPrestamoUseCase ni el resto del sistema interno.
Solo sería necesario crear un nuevo adaptador, por ejemplo:
NuevoProveedorCatalogoAdapter implements CatalogoBiblioteca
Mientras respete la interfaz interna:
Libro buscarLibro(String isbn);

El resto del sistema seguirá funcionando igual. Esto reduce el impacto del cambio y protege la lógica de negocio frente a detalles externos como SOAP, REST, XML, JSON o nombres distintos de métodos.