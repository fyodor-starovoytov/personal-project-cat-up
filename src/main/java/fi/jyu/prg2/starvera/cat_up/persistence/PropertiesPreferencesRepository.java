package fi.jyu.prg2.starvera.cat_up.persistence;

import fi.jyu.prg2.starvera.cat_up.model.Cat;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

public class PropertiesPreferencesRepository implements CatPreferencesRepository {
    private final Path saveFile;

    public PropertiesPreferencesRepository(Path saveFile) {
        this.saveFile = saveFile;
    }

    @Override
    public CatPreferences load() throws IOException {
        Properties values = new Properties();

        try (InputStream input = Files.newInputStream(saveFile)) {
            values.load(input);
        } catch (NoSuchFileException e) {
            return CatPreferences.DEFAULT;
        }

        String colour = values.getProperty("colour", CatPreferences.DEFAULT.getColour());
        String font = values.getProperty("font", CatPreferences.DEFAULT.getFontName());
        return new CatPreferences(colour, font);
    }

    @Override
    public void save(CatPreferences catPreferences) throws IOException {
        Properties values = new Properties();
        values.setProperty("font", catPreferences.getFontName());
        values.setProperty("colour", catPreferences.getColour());

        Path temporaryFile = Files.createTempFile(saveFile.getParent(), ".cat-up-", ".tmp");
        try {
            try (OutputStream output = Files.newOutputStream(temporaryFile)) {
                values.store(output, "Cat Up preferences");
            }
            Files.move(temporaryFile, saveFile, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }
}
