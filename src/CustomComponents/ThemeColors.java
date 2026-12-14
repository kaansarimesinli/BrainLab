package CustomComponents;

import java.awt.Color;

public class ThemeColors {
    public static boolean isDark;

    public static final Color LIGHT_BG = new Color(235, 244, 252);
    public static final Color DARK_BG  = new Color(16, 22, 38);

    public static final Color LIGHT_TEXT = new Color(16, 22, 38);
    public static final Color DARK_TEXT  = new Color(235, 244, 252);
    
    public static Color background() {
        return isDark ? DARK_BG : LIGHT_BG;
    }

    public static Color text() {
        return isDark ? DARK_TEXT : LIGHT_TEXT;
    }
}