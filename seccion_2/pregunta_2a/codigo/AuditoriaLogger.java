package seccion_2.pregunta_2a.codigo;


public final class AuditoriaLogger {

    private static AuditoriaLogger instancia;

    private AuditoriaLogger() {
        // Constructor privado para impedir instanciación externa.
    }

    public static synchronized AuditoriaLogger getInstancia() {
        if (instancia == null) {
            instancia = new AuditoriaLogger();
        }
        return instancia;
    }

    public void registrar(String evento, String usuario) {
        String registro = "[AUDITORIA] Usuario: " + usuario + " | Evento: " + evento;
        System.out.println(registro);

        // En un sistema real, aquí se escribiría en una tabla centralizada,
        // archivo de auditoría, cola de eventos o servicio de logging.
    }
}