package fi.jyu.prg2.starvera.cat_up.model;

/**
 * The saved appearance of the user's cat.
 */
public final class CatPreferences {
    public static final CatPreferences DEFAULT = new CatPreferences("brown", "Luminari");

    private final String colour;
    private final String fontName;

    public CatPreferences(String colour, String fontName) {
        this.colour = colour;
        this.fontName = fontName;
    }

    public String getColour() {
        return colour;
    }

    public String getFontName() {
        return fontName;
    }
}
