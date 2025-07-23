package patterns.creational.multiton;

public class App {
    public static void main(String[] args) {
        Theme lightTheme1 = ThemeFactory.getTheme(ThemeType.LIGHT);
        Theme lightTheme2 = ThemeFactory.getTheme(ThemeType.LIGHT);
        Theme darkTheme = ThemeFactory.getTheme(ThemeType.DARK);

        lightTheme1.apply();
        darkTheme.apply();

        System.out.println("¿lightTheme1 y lightTheme2 son el mismo objeto? " +
                (lightTheme1 == lightTheme2));
    }
}
