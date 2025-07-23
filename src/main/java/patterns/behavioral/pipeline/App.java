package patterns.behavioral.pipeline;

public class App {
    public static void main(String[] args) {
        Pipeline pipeline = new Pipeline()
                .agregarTarea(new EliminarEspaciosTarea())
                .agregarTarea(new MayusculasTarea())
                .agregarTarea(new AgregarPrefijoTarea());

        String entrada = "   hola mundo  ";
        String salida = pipeline.ejecutar(entrada);

        System.out.println("🔧 Resultado final: " + salida);
    }
}
