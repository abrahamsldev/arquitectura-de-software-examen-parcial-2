El componente ControladorPrestamos recibe las solicitudes HTTP relacionadas con préstamos. Este componente pertenece a la capa de entrada del backend y transforma la petición de la Web App en una llamada al caso de uso correspondiente.

El componente RegistrarPrestamoUseCase contiene la lógica principal del caso de uso para registrar un préstamo. Este componente coordina validaciones, consulta al catálogo, cobro de fianza, persistencia y auditoría.

El componente FabricaDeUsuarios aplica el patrón Factory. Su responsabilidad es crear objetos de tipo Usuario sin que el código cliente conozca las clases concretas como Estudiante, Bibliotecario o Admin.

El componente CatalogoCETYSAdapter aplica el patrón Adapter. Su responsabilidad es adaptar el servicio SOAP externo del Catálogo CETYS a la interfaz interna CatalogoBiblioteca.

El componente PagosBancariosAdapter también aplica Adapter. Su responsabilidad es adaptar la API REST del banco a la interfaz interna que el sistema espera para cobrar fianzas o multas.

El componente DirectorioLDAPAdapter adapta el sistema LDAP institucional a una interfaz interna de autenticación y consulta de usuarios.

El componente SolicitudPrestamoBuilder aplica el patrón Builder. Su responsabilidad es construir objetos SolicitudPrestamo válidos, permitiendo campos obligatorios y opcionales.

El componente AuditoriaLogger aplica el patrón Singleton. Su responsabilidad es mantener un único registro centralizado de auditoría para todo el sistema.

El componente RepositorioPrestamos representa una abstracción de persistencia. Esto permite que el caso de uso dependa de una interfaz y no directamente de MySQL.

El componente RepositorioPrestamosMySQL es la implementación concreta de esa interfaz para guardar datos en MySQL.