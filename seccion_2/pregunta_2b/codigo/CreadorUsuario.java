package seccion_2.pregunta_2b.codigo;
@FunctionalInterface
public interface CreadorUsuario {
    Usuario crear(String id, String nombre);
}