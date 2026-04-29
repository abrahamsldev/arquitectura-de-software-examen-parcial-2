# Arquitectura de Software - 2do Parcial

Repositorio con la resolución del examen de **Arquitectura de Software** organizado por secciones, preguntas, código fuente Java, diagramas UML/PlantUML y justificaciones escritas.

## Estructura del repositorio

El contenido está separado por secciones del examen:

- `seccion_1/`
	- `pregunta_1a/`
	- `pregunta_1b/`
	- `pregunta_1c/`
- `seccion_2/`
	- `pregunta_2a/` (Singleton / auditoría)
	- `pregunta_2b/` (Factory)
	- `pregunta_2c/` (Adapter)
	- `pregunta_2d/` (Builder)
- `seccion_3/`
	- `pregunta_3a/` (refactorización SOLID)
	- `pregunta_3b/` (caso de uso independiente e inversiones de dependencias)
- `seccion_4/`
	- `pregunta4/` (adaptación de servicio externo de pagos)

En cada pregunta puedes encontrar combinaciones de:

- `codigo/`: implementación Java.
- `diagrama_uml/` o `diagrama_imagen/`: diagramas de apoyo.
- `justificacion.md`, `reflexion.md`, `respuesta.md`, `contexto.md`, `propuesta.md`: documentación del razonamiento.

## Requisitos

- Java 17+ (recomendado).
- `javac` y `java` en el `PATH`.
- Opcional: PlantUML para visualizar o regenerar `.puml`.

## Cómo compilar y ejecutar ejemplos Java

Como no es un proyecto Maven/Gradle, se compila por carpeta o por archivo.

### Opción 1: Compilar toda una carpeta de código

Ejemplo con la pregunta 2d:

```bash
javac seccion_2/pregunta_2d/codigo/*.java && java -cp . seccion_2.pregunta_2d.codigo.EjemploBuilder
```
## Nota sobre diagramas

Los archivos `.puml` están incluidos como fuente de diagramas UML. Si usas una extensión de PlantUML en VS Code podrás previsualizarlos directamente.

## Objetivo

Este repositorio prioriza la demostración de conceptos de arquitectura y patrones de diseño:

- Principios SOLID.
- Inversión de dependencias y separación por interfaces.
- Patrones creacionales y estructurales (Singleton, Factory, Builder, Adapter).
- Justificación técnica mediante reflexión y documentación por pregunta.