package patterns.architectural.microfrontends.modules;

import patterns.architectural.microfrontends.core.MicroFrontend;

public class UsuariosMF implements MicroFrontend {
    public String getNombre() {
        return "usuarios";
    }

    public void render() {
        System.out.println("👤 Componente Usuarios: Perfil de usuario");
    }
}
