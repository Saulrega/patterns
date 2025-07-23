package patterns.behavioral.contextobject;

public class ServicioAuditoria {
    public void registrarAcceso(Contexto contexto) {
        System.out.println("📝 Auditando acceso de " + contexto.getUsuario() + " desde " + contexto.getIp());
    }
}

