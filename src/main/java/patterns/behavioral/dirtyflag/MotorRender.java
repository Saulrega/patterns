package patterns.behavioral.dirtyflag;

public class MotorRender {
    public void renderizar(Modelo3D modelo) {
        if (modelo.isDirty()) {
            System.out.println("🎨 Renderizando modelo con textura: " + modelo.getTextura());
            modelo.limpiarBandera();
        } else {
            System.out.println("✅ Modelo sin cambios. Se evita renderizado.");
        }
    }
}

