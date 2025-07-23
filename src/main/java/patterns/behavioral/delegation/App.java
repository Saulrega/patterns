package patterns.behavioral.delegation;

public class App {
    public static void main(String[] args) {
        ImpresoraCanon canon = new ImpresoraCanon();
        ImpresoraDelegada delegada = new ImpresoraDelegada(canon);

        delegada.imprimir("Este documento ha sido delegado.");
    }
}

