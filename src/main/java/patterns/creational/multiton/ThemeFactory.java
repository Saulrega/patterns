package patterns.creational.multiton;

import java.util.EnumMap;
import java.util.Map;

public class ThemeFactory {
    private static final Map<ThemeType, Theme> themes = new EnumMap<>(ThemeType.class);

    static {
        themes.put(ThemeType.LIGHT, new Theme("Light", "#FFFFFF", "#000000"));
        themes.put(ThemeType.DARK, new Theme("Dark", "#000000", "#FFFFFF"));
        themes.put(ThemeType.HIGH_CONTRAST, new Theme("High Contrast", "#000000", "#FFD700"));
    }

    public static Theme getTheme(ThemeType type) {
        return themes.get(type);
    }
}
