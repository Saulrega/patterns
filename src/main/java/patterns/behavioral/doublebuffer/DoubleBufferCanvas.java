package patterns.behavioral.doublebuffer;

public class DoubleBufferCanvas {
    private Buffer frontBuffer;
    private Buffer backBuffer;

    public DoubleBufferCanvas() {
        this.frontBuffer = new Buffer("Frontal");
        this.backBuffer = new Buffer("Trasero");
    }

    public void renderizar(String figura) {
        System.out.println("🖌️ Dibujando en buffer trasero...");
        backBuffer.dibujar(figura);
        intercambiarBuffers();
        System.out.println("🖥️ Mostrando: " + frontBuffer.obtenerContenido());
    }

    private void intercambiarBuffers() {
        Buffer temp = frontBuffer;
        frontBuffer = backBuffer;
        backBuffer = temp;
        System.out.println("🔄 Buffers intercambiados.");
    }
}

