package patterns.behavioral.fluent;

public class Pizza {
    private String masa;
    private String salsa;
    private String queso;
    private String topping;

    public Pizza conMasa(String masa) {
        this.masa = masa;
        return this;
    }

    public Pizza conSalsa(String salsa) {
        this.salsa = salsa;
        return this;
    }

    public Pizza conQueso(String queso) {
        this.queso = queso;
        return this;
    }

    public Pizza conTopping(String topping) {
        this.topping = topping;
        return this;
    }

    public void hornear() {
        System.out.println("🍕 Horneando pizza con:");
        System.out.println("- Masa: " + masa);
        System.out.println("- Salsa: " + salsa);
        System.out.println("- Queso: " + queso);
        System.out.println("- Topping: " + topping);
    }
}
