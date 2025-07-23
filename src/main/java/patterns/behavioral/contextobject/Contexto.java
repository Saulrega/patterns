package patterns.behavioral.contextobject;

public class Contexto {
    private String usuario;
    private String rol;
    private String ip;

    public Contexto(String usuario, String rol, String ip) {
        this.usuario = usuario;
        this.rol = rol;
        this.ip = ip;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getRol() {
        return rol;
    }

    public String getIp() {
        return ip;
    }
}
