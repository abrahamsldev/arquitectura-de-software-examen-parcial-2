package seccion_2.pregunta_2c.codigo;

public class CatalogoCETYSService {

    public ResultadoSOAP consultarObra(String codigoCETYS, String formato) {
        // Simulación de llamada SOAP.
        return new ResultadoSOAP(
                codigoCETYS,
                "Ingeniería de Software",
                "Ian Sommerville",
                "DISPONIBLE"
        );
    }
}