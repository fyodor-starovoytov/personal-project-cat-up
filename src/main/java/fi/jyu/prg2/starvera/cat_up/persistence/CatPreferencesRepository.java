package fi.jyu.prg2.starvera.cat_up.persistence;

import fi.jyu.prg2.starvera.cat_up.model.Cat;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;

import java.io.IOException;

public interface CatPreferencesRepository {
    CatPreferences load() throws RepositoryException, IOException;

    void save(CatPreferences preferences) throws RepositoryException, IOException;
}
