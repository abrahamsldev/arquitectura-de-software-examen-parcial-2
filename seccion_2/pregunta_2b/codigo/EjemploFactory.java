package seccion_2.pregunta_2b.codigo;


public class EjemploFactory {

    public static void main(String[] args) {
        FabricaDeUsuarios fabrica = new FabricaDeUsuarios();

        Usuario estudiante = fabrica.crearUsuario("ESTUDIANTE", "A001", "María López");
        Usuario bibliotecario = fabrica.crearUsuario("BIBLIOTECARIO", "B010", "Carlos Pérez");
        Usuario admin = fabrica.crearUsuario("ADMIN", "AD01", "Laura Torres");

        System.out.println(estudiante.getNombre() + " - " + estudiante.getRol());
        System.out.println(bibliotecario.getNombre() + " - " + bibliotecario.getRol());
        System.out.println(admin.getNombre() + " - " + admin.getRol());
    }
}