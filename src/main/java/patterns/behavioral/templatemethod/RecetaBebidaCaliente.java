package patterns.behavioral.templatemethod;

public abstract class RecetaBebidaCaliente {

    // Template Method
    public final void preparar() {
        hervirAgua();
        agregarIngredientePrincipal();
        verterEnTaza();
        agregarExtras(); // Hook opcional
    }

    private void hervirAgua() {
        System.out.println("💧 Hervir agua");
    }

    protected abstract void agregarIngredientePrincipal();

    private void verterEnTaza() {
        System.out.println("☕ Verter en taza");
    }

    // Hook: opcional de sobreescribir
    protected void agregarExtras() {
        // Nada por defecto
    }
}

