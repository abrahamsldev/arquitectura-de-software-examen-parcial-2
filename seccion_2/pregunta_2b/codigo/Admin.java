package seccion_2.pregunta_2b.codigo;

public class Admin implements Usuario {

    private final String id;
    private final String nombre;

    public Admin(String id, String nombre) {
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
        return "ADMIN";
    }

    @Override
    public boolean puedeSolicitarPrestamo() {
        return false;
    }
}