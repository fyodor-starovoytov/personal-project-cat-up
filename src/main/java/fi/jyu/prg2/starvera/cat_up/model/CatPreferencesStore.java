package fi.jyu.prg2.starvera.cat_up.model;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/** Reads and writes the one settings file in the user's home directory. */
public final class CatPreferencesStore {
    private static final Path FILE =
            Paths.get(System.getProperty("user.home"), ".cat-up.properties");

    private CatPreferencesStore() {
    }

    public static CatPreferences load() throws IOException {
        Properties values = new Properties();

        try (InputStream input = Files.newInputStream(FILE)) {
            values.load(input);
        } catch (NoSuchFileException e) {
            return CatPreferences.DEFAULT;
        }

        return new CatPreferences(
                values.getProperty("colour", CatPreferences.DEFAULT.getColour()),
                values.getProperty("font", CatPreferences.DEFAULT.getFontName())
        );
    }

    public static void save(CatPreferences preferences) throws IOException {
        Properties values = new Properties();
        values.setProperty("colour", preferences.getColour());
        values.setProperty("font", preferences.getFontName());


        Path temporaryFile = Files.createTempFile(FILE.getParent(), ".cat-up-", ".tmp");
        try {
            try (OutputStream output = Files.newOutputStream(temporaryFile)) {
                values.store(output, "Cat Up preferences");
            }
            Files.move(temporaryFile, FILE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }
}
