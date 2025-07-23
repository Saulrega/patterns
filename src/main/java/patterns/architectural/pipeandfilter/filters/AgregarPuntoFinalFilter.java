package patterns.architectural.pipeandfilter.filters;

public class AgregarPuntoFinalFilter implements Filtro {
    public String procesar(String entrada) {
        return entrada.endsWith(".") ? entrada : entrada + ".";
    }
}
