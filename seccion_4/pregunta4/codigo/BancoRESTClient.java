package seccion_4.pregunta4.codigo;

public class BancoRESTClient {

    public RespuestaBanco realizarCobro(String referenciaCliente, double cantidad, String firma) {
        // Simulación de llamada REST al banco.
        return new RespuestaBanco(true, "COBRO_APROBADO");
    }
}