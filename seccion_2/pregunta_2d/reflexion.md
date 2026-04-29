Conviene que SolicitudPrestamo sea inmutable porque representa una solicitud ya validada. Una vez creada, sus datos no deberían cambiar de forma accidental.

Esto evita problemas como:
Que se cambie el estudiante después de aprobar la solicitud;
Que se modifique el libro sin dejar rastro;
Que se altere la fecha de devolución sin auditoría;
Inconsistencias entre préstamo, multa y pago de fianza;
Errores en procesos concurrentes.

La inmutabilidad hace que el objeto sea más seguro, más fácil de probar y más confiable dentro del flujo del sistema.