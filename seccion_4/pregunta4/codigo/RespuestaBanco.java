package seccion_4.pregunta4.codigo;

public class RespuestaBanco {

    private final boolean exitoso;
    private final String mensaje;

    public RespuestaBanco(boolean exitoso, String mensaje) {
        this.exitoso = exitoso;
        this.mensaje = mensaje;
    }

    public boolean isExitoso() {
        return exitoso;
    }

    public String getMensaje() {
        return mensaje;
    }
}
