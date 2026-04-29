package seccion_2.pregunta_2b.codigo;


import java.util.HashMap;
import java.util.Map;

public class FabricaDeUsuarios {

    private final Map<String, CreadorUsuario> creadores = new HashMap<>();

    public FabricaDeUsuarios() {
        registrarTipo("ESTUDIANTE", Estudiante::new);
        registrarTipo("BIBLIOTECARIO", Bibliotecario::new);
        registrarTipo("ADMIN", Admin::new);
    }

    public void registrarTipo(String tipo, CreadorUsuario creador) {
        creadores.put(tipo.toUpperCase(), creador);
    }

    public Usuario crearUsuario(String tipo, String id, String nombre) {
        CreadorUsuario creador = creadores.get(tipo.toUpperCase());

        if (creador == null) {
            throw new IllegalArgumentException("Tipo de usuario no soportado: " + tipo);
        }

        return creador.crear(id, nombre);
    }
}