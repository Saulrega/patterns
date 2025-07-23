package patterns.architectural.pipeandfilter.filters;

public class RemoverEspaciosFilter implements Filtro {
    public String procesar(String entrada) {
        return entrada.trim().replaceAll("\\s+", " ");
    }
}
