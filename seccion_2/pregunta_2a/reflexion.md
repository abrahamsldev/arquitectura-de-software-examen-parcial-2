Reflexión

En este sistema, el Singleton resuelve el problema de tener un único registro de auditoría centralizado. Esto es crítico porque todas las acciones relevantes deben quedar registradas en el mismo lugar: préstamos, devoluciones, multas, reservas, autenticaciones y cobros.

Si existieran dos instancias simultáneas de AuditoriaLogger, podrían aparecer problemas como:

Eventos registrados en lugares diferentes;
Pérdida de trazabilidad;
Inconsistencias en auditoría;
Dificultad para reconstruir qué usuario hizo qué acción;
Incumplimiento del requisito crítico del rector: un solo log de auditoría en todo el sistema.