package seccion_2.pregunta_2c.codigo;

public class ResultadoSOAP {

    private final String codigo;
    private final String nombreObra;
    private final String autorPrincipal;
    private final String estado;

    public ResultadoSOAP(String codigo, String nombreObra, String autorPrincipal, String estado) {
        this.codigo = codigo;
        this.nombreObra = nombreObra;
        this.autorPrincipal = autorPrincipal;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreObra() {
        return nombreObra;
    }

    public String getAutorPrincipal() {
        return autorPrincipal;
    }

    public String getEstado() {
        return estado;
    }
}