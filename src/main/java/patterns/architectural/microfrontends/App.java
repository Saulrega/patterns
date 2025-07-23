package patterns.architectural.microfrontends;

import patterns.architectural.microfrontends.core.MicroFrontend;
import patterns.architectural.microfrontends.modules.*;

import java.util.*;

public class App {
    public static void main(String[] args) {
        Map<String, MicroFrontend> mfs = new HashMap<>();
        mfs.put("productos", new ProductosMF());
        mfs.put("usuarios", new UsuariosMF());

        renderizarRuta("/productos", mfs);
        renderizarRuta("/usuarios", mfs);
        renderizarRuta("/no-existe", mfs);
    }

    private static void renderizarRuta(String ruta, Map<String, MicroFrontend> mfs) {
        String key = ruta.replace("/", "");
        MicroFrontend mf = mfs.get(key);

        System.out.println("\n🔗 Ruta solicitada: " + ruta);
        if (mf != null) {
            mf.render();
        } else {
            System.out.println("❌ Módulo no encontrado");
        }
    }
}
