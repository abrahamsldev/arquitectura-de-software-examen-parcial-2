La interfaz RepositorioPrestamos debe ubicarse en la capa de Use Cases o en una capa de dominio/aplicación cercana al caso de uso.

La razón es que el caso de uso necesita expresar lo que requiere de la persistencia, pero no debe conocer cómo se implementa.

Es decir, el caso de uso dice:
“Necesito guardar un préstamo”.

Pero no debe saber si se guarda en:

MySQL
MongoDB
PostgreSQL
archivo
servicio externo