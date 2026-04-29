Operación:
“Un estudiante solicita un préstamo y el sistema cobra la fianza al Sistema de Pagos Bancario.”

Flujo cronológico
1. El Estudiante usa la Web App.
2. La Web App envía la solicitud al ControladorPrestamos.
3. El ControladorPrestamos usa SolicitudPrestamoBuilder para construir una solicitud válida.
4. El ControladorPrestamos llama a RegistrarPrestamoUseCase.
5. El RegistrarPrestamoUseCase valida al estudiante mediante DirectorioLDAPAdapter.
6. El RegistrarPrestamoUseCase consulta el libro mediante CatalogoCETYSAdapter.
7. El RegistrarPrestamoUseCase solicita el cobro de fianza mediante PagosBancariosAdapter.
8. El PagosBancariosAdapter traduce la llamada interna al formato REST del banco.
9. El banco confirma el cobro.
10. El RegistrarPrestamoUseCase guarda el préstamo mediante RepositorioPrestamos.
11. RepositorioPrestamosMySQL persiste el préstamo en MySQL.
12. AuditoriaLogger registra el evento en el log centralizado.
13. El sistema responde a la Web App.
14. La Web App muestra confirmación al estudiante.

Decisión arquitectónica importante

Una decisión arquitectónica clave fue colocar la lógica principal en RegistrarPrestamoUseCase y no en el controlador web.

Esto es correcto porque el caso de uso debe ser independiente de:

Next.js;
Spring MVC;
MySQL;
SOAP;
REST bancario;
LDAP;
detalles de infraestructura.

El controlador solo recibe la petición HTTP y delega al caso de uso.
Los sistemas externos se conectan mediante interfaces y adapters.

La ventaja es que el sistema queda más mantenible, extensible y testeable. Por ejemplo, si en el futuro el banco cambia su API REST, solo se modifica o reemplaza PagosBancariosAdapter, pero no se toca RegistrarPrestamoUseCase.


Código complementario del Adapter de pagos

Como en el flujo aparece el cobro de fianza, se propone esta interfaz interna:

ServicioPagos.java
BancoRESTClient.java
RespuestaBanco.java
PagosBancariosAdapter.java