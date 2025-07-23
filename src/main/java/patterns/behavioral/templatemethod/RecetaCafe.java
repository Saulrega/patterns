package patterns.behavioral.templatemethod;

public class RecetaCafe extends RecetaBebidaCaliente {
    @Override
    protected void agregarIngredientePrincipal() {
        System.out.println("☕ Agregar café molido");
    }

    @Override
    protected void agregarExtras() {
        System.out.println("🥄 Agregar azúcar y leche");
    }
}

