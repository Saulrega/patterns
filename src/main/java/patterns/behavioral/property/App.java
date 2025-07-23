package patterns.behavioral.property;

public class App {
    public static void main(String[] args) {
        PersonajeJuego mago = new PersonajeJuego("Merlín");

        // Agregamos propiedades dinámicas
        mago.getPropiedades().agregar("nivel", 10);
        mago.getPropiedades().agregar("mana", 250);
        mago.getPropiedades().agregar("clase", "Mago");
        mago.getPropiedades().agregar("hechizo", "Bola de fuego");

        // Acceso dinámico
        System.out.println("🧙 Nombre: " + mago.getNombre());
        System.out.println("🔢 Nivel: " + mago.getPropiedades().obtener("nivel"));
        System.out.println("🔮 Hechizo: " + mago.getPropiedades().obtener("hechizo"));

        // Modificación
        mago.getPropiedades().agregar("mana", 300);
        System.out.println("💧 Mana actualizado: " + mago.getPropiedades().obtener("mana"));
    }
}

