package seccion_4.pregunta4.codigo;

public class PagosBancariosAdapter implements ServicioPagos {

    private final BancoRESTClient bancoRESTClient;

    public PagosBancariosAdapter(BancoRESTClient bancoRESTClient) {
        this.bancoRESTClient = bancoRESTClient;
    }

    @Override
    public boolean cobrarFianza(String idEstudiante, double monto) {
        String firma = generarFirma(idEstudiante, monto);

        RespuestaBanco respuesta = bancoRESTClient.realizarCobro(
                idEstudiante,
                monto,
                firma
        );

        return respuesta.isExitoso();
    }

    private String generarFirma(String idEstudiante, double monto) {
        return "FIRMA-" + idEstudiante + "-" + monto;
    }
}