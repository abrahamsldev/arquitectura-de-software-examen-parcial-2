package seccion_2.pregunta_2b.codigo;


public class Estudiante implements Usuario {

    private final String id;
    private final String nombre;

    public Estudiante(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getRol() {
        return "ESTUDIANTE";
    }

    @Override
    public boolean puedeSolicitarPrestamo() {
        return true;
    }
}