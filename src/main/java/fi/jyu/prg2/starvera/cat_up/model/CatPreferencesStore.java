package fi.jyu.prg2.starvera.cat_up.model;

import fi.jyu.prg2.starvera.cat_up.persistence.CatPreferencesRepository;
import fi.jyu.prg2.starvera.cat_up.persistence.CatRepository;
import fi.jyu.prg2.starvera.cat_up.persistence.RepositoryException;

import java.io.IOException;

//TODO add mock repo tests

/**
 * Reads and writes the one settings file in the user's home directory.
 */
public final class CatPreferencesStore {
    private final CatPreferencesRepository catRepository;

    public CatPreferencesStore(CatPreferencesRepository catRepository) {
        this.catRepository = catRepository;
    }

    public CatPreferences load() throws IOException {
        try {
            return catRepository.load();
        } catch (RepositoryException e) {
            System.out.println(e.getMessage());
        }
        return CatPreferences.DEFAULT;
    }

    public void save(CatPreferences preferences) throws IOException {
        try {
            catRepository.save(preferences);
        } catch (RepositoryException e) {
            System.out.println(e.getMessage());
        }
    }
}
