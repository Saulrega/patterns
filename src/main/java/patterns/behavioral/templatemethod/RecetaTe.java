package patterns.behavioral.templatemethod;

public class RecetaTe extends RecetaBebidaCaliente {
    @Override
    protected void agregarIngredientePrincipal() {
        System.out.println("🫖 Agregar bolsita de té");
    }

    @Override
    protected void agregarExtras() {
        System.out.println("🍋 Agregar rodaja de limón");
    }
}

