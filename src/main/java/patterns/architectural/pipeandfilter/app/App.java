package patterns.architectural.pipeandfilter.app;

import patterns.architectural.pipeandfilter.filters.*;

import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Filtro> pipeline = List.of(
                new RemoverEspaciosFilter(),
                new MayusculasFilter(),
                new AgregarPuntoFinalFilter()
        );

        String entrada = "   hola    mundo   ";
        String salida = entrada;

        for (Filtro filtro : pipeline) {
            salida = filtro.procesar(salida);
        }

        System.out.println("🚀 Resultado final: " + salida);
    }
}
