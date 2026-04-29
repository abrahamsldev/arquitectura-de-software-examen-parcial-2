Para registra un nuevo tipo se hace lo siguiente:

FabricaDeUsuarios fabrica = new FabricaDeUsuarios();
fabrica.registrarTipo("POSGRADO", Posgrado::new);
Usuario usuarioPosgrado = fabrica.crearUsuario("POSGRADO", "P001", "Ana Ramírez");

Con esta versión, la fábrica permite registrar nuevos tipos de usuario sin modificar las clases existentes. Esto cumple con el principio Open/Closed Principle, porque el sistema queda abierto a extensión, pero cerrado a modificación.