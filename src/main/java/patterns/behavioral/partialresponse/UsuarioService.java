package patterns.behavioral.partialresponse;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class UsuarioService {
    public Map<String, Object> construirRespuestaParcial(Usuario usuario, Set<String> campos) {
        Map<String, Object> respuesta = new HashMap<>();

        if (campos.contains("nombre")) respuesta.put("nombre", usuario.getNombre());
        if (campos.contains("email")) respuesta.put("email", usuario.getEmail());
        if (campos.contains("telefono")) respuesta.put("telefono", usuario.getTelefono());
        if (campos.contains("direccion")) respuesta.put("direccion", usuario.getDireccion());

        return respuesta;
    }
}

