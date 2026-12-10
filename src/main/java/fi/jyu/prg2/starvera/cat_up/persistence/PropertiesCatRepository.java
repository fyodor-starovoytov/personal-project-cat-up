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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

public class PropertiesCatRepository implements CatRepository{
    private final Path saveFile;
    public static final int DEFAULT_SIZE = 4;

    public PropertiesCatRepository(Path saveFile) {
        this.saveFile = saveFile;
    }

    @Override
    public List<Cat> load() throws IOException {
        Properties values = new Properties();

        try (InputStream input = Files.newInputStream(saveFile)) {
            values.load(input);
        } catch (NoSuchFileException e) {
            List<Cat> cats = new ArrayList<>();
            for(int i = 0; i < DEFAULT_SIZE; i++)
                cats.add(new Cat("Luca", CatPreferences.DEFAULT));
            return cats;
        }

        int size = Integer.parseInt(values.getProperty("size", String.valueOf(DEFAULT_SIZE)));
        List<Cat> cats = new ArrayList<>();
        for(int i = 0; i < size; i++) {
            CatPreferences catPreferences = new CatPreferences(
                    values.getProperty("cat." + i + ".preferences.colour", Cat.DEFAULT.getCatPreferences().getColour()),
                    values.getProperty("cat." + i + ".preferences.fontName", Cat.DEFAULT.getCatPreferences().getFontName()));
            String name = values.getProperty("cat." + i + ".name", Cat.DEFAULT.getName());
            cats.add(new Cat(name, catPreferences));
        }
        return cats;
    }

    @Override
    public void save(List<Cat> cats) throws IOException {
        Properties values = new Properties();
        values.setProperty("size", String.valueOf(cats.size()));
        for (int i = 0; i < cats.size(); i++) {
            Cat cat = cats.get(i);
            values.setProperty("cat." + i + ".preferences.fontName", cat.getCatPreferences().getFontName());
            values.setProperty("cat." + i + ".preferences.colour", cat.getCatPreferences().getColour());
            values.setProperty("cat." + i + ".name", cat.getName());
        }
        Path temporaryFile = Files.createTempFile(saveFile.getParent(), ".cat-", ".tmp");
        try {
            try (OutputStream output = Files.newOutputStream(temporaryFile)) {
                values.store(output, "Cats");
            }
            Files.move(temporaryFile, saveFile, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }
}
