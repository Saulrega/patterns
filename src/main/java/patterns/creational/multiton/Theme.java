package patterns.creational.multiton;

public class Theme {
    private final String name;
    private final String background;
    private final String fontColor;

    public Theme(String name, String background, String fontColor) {
        this.name = name;
        this.background = background;
        this.fontColor = fontColor;
    }

    public void apply() {
        System.out.println("Aplicando tema: " + name +
                " (Fondo: " + background + ", Color fuente: " + fontColor + ")");
    }
}
