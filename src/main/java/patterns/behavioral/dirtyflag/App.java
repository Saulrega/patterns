package patterns.behavioral.dirtyflag;

public class App {
    public static void main(String[] args) {
        Modelo3D modelo = new Modelo3D();
        MotorRender motor = new MotorRender();

        modelo.setTextura("Metal");
        motor.renderizar(modelo); // Renderiza

        motor.renderizar(modelo); // No renderiza

        modelo.setTextura("Madera");
        motor.renderizar(modelo); // Renderiza de nuevo
    }
}

