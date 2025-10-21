package net.titan.designpatterns.prototype;

public class CacheTheme {

    private ThemeClaire themeClaire;
    private ThemeSombre themeSombre;

    public CacheTheme(ThemeClaire themeClaire, ThemeSombre themeSombre) {
        this.themeClaire = themeClaire;
        this.themeSombre = themeSombre;
    }

    public ThemeClaire getThemeClaire() {
        return themeClaire.cloneProfonde();
    }

    public ThemeSombre getThemeSombre() {
        return themeSombre.cloneProfonde();
    }
}
