package seccion_3.pregunta_3b.codigo;

public class Usuario {

    private final String id;
    private final String nombre;
    private final String rol;
    private final boolean activo;
    private final boolean bloqueado;

    public Usuario(String id, String nombre, String rol) {
        this(id, nombre, rol, true, false);
    }

    public Usuario(String id, String nombre, String rol, boolean activo, boolean bloqueado) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
        this.activo = activo;
        this.bloqueado = bloqueado;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRol() {
        return rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public boolean puedeSolicitarPrestamo() {
        return activo && !bloqueado;
    }
}
