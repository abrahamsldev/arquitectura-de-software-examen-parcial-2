El constructor de AuditoriaLogger es privado para impedir que otras clases puedan ejecutar:
new AuditoriaLogger();

De esa forma, la única manera de obtener el logger es usando:
AuditoriaLogger.getInstancia();

Esto asegura que todo el sistema use el mismo punto centralizado para registrar eventos de auditoría.