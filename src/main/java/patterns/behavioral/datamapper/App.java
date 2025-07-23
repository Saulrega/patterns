package patterns.behavioral.datamapper;

public class App {
    public static void main(String[] args) {
        UsuarioMapper mapper = new UsuarioMapper(BaseDeDatosSimulada.obtenerTablaUsuarios());

        Usuario usuario1 = new Usuario(1, "Carlos");
        Usuario usuario2 = new Usuario(2, "Lucía");

        mapper.insertar(usuario1);
        mapper.insertar(usuario2);

        System.out.println("📦 Usuario cargado: " + mapper.buscarPorId(1));

        mapper.actualizar(new Usuario(1, "Carlos R."));
        System.out.println("🔄 Usuario actualizado: " + mapper.buscarPorId(1));

        mapper.eliminar(usuario2);
        System.out.println("❌ ¿Usuario 2 existe?: " + (mapper.buscarPorId(2) != null));
    }
}

