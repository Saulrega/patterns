package patterns.behavioral.muteidiom;

public class App {
    public static void main(String[] args) {
        try {
            usarRecursoConMute();
        } catch (Exception e) {
            System.out.println("🔴 Excepción principal: " + e.getMessage());
        }
    }

    private static void usarRecursoConMute() {
        RecursoFalso recurso = null;
        try {
            recurso = new RecursoFalso("fallido");
            recurso.hacerAlgo(); // Esto lanza una excepción
        } catch (RuntimeException e) {
            System.out.println("❗ Se capturó excepción en try: " + e.getMessage());
            throw e;
        } finally {
            if (recurso != null) {
                try {
                    recurso.close(); // Esto lanzaría otra excepción
                } catch (Exception mute) {
                    System.out.println("🫢 Se ignoró excepción al cerrar recurso: " + mute.getMessage());
                    // Mute Idiom: no propagamos la excepción
                }
            }
        }
    }
}
