package patterns.architectural.interceptingfilter.core;

public class Response {
    private String resultado;

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public void render() {
        System.out.println("📤 Respuesta: " + resultado);
    }
}
