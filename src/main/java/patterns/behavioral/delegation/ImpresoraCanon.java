package patterns.behavioral.delegation;

public class ImpresoraCanon implements Impresora {
    @Override
    public void imprimir(String mensaje) {
        System.out.println("🖨️ Canon: " + mensaje);
    }
}
