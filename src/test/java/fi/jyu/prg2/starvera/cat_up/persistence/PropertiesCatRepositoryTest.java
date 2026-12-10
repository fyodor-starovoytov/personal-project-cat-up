package fi.jyu.prg2.starvera.cat_up.persistence;

import fi.jyu.prg2.starvera.cat_up.model.Cat;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PropertiesCatRepositoryTest {
    @TempDir
    Path tempDir;

    @Test
    void loadReturnsThreeEmptySlotsWhenNoSaveExists() throws IOException {
        PropertiesCatRepository repository = new PropertiesCatRepository(tempDir.resolve("cats.properties"));

        List<Cat> cats = repository.load();

        assertEquals(3, cats.size());
        assertEquals("", cats.get(0).getName());
        assertEquals("", cats.get(1).getName());
        assertEquals("", cats.get(2).getName());
    }

    @Test
    void saveAndLoadPreservesCatsAndEmptySlots() throws IOException {
        PropertiesCatRepository repository = new PropertiesCatRepository(tempDir.resolve("cats.properties"));
        List<Cat> cats = new ArrayList<>(repository.load());
        cats.set(1, new Cat("Mittens", new CatPreferences("black", "Luminari")));

        repository.save(cats);
        List<Cat> loaded = repository.load();

        assertEquals(3, loaded.size());
        assertEquals("", loaded.get(0).getName());
        assertEquals("Mittens", loaded.get(1).getName());
        assertEquals("black", loaded.get(1).getCatPreferences().getColour());
        assertEquals("", loaded.get(2).getName());
    }
}
