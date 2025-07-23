package patterns.architectural.clean.interfaces;

import patterns.architectural.clean.usecases.CrearUsuarioUseCase;

public class ConsolaControlador {
    private final CrearUsuarioUseCase useCase;

    public ConsolaControlador(CrearUsuarioUseCase useCase) {
        this.useCase = useCase;
    }

    public void crearUsuario(String nombre, String email) {
        useCase.ejecutar(nombre, email);
    }
}
