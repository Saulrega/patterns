package patterns.architectural.clean.app;

import patterns.architectural.clean.infrastructure.UsuarioRepositoryMemoria;
import patterns.architectural.clean.interfaces.ConsolaControlador;
import patterns.architectural.clean.usecases.CrearUsuarioUseCase;

public class App {
    public static void main(String[] args) {
        var repo = new UsuarioRepositoryMemoria();
        var useCase = new CrearUsuarioUseCase(repo);
        var controller = new ConsolaControlador(useCase);

        controller.crearUsuario("Mario", "mario@email.com");
        controller.crearUsuario("Lucía", "lucia@email.com");

        System.out.println("Usuarios registrados:");
        repo.obtenerTodos().forEach(System.out::println);
    }
}
