package patterns.behavioral.doublebuffer;

public class App {
    public static void main(String[] args) throws InterruptedException {
        DoubleBufferCanvas canvas = new DoubleBufferCanvas();

        canvas.renderizar("🌳 Árbol");
        Thread.sleep(1000);
        canvas.renderizar("🏠 Casa");
        Thread.sleep(1000);
        canvas.renderizar("🚗 Auto");
    }
}

