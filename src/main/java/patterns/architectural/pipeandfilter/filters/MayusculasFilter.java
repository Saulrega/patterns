package patterns.architectural.pipeandfilter.filters;

public class MayusculasFilter implements Filtro {
    public String procesar(String entrada) {
        return entrada.toUpperCase();
    }
}
