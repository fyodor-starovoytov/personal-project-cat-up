package fi.jyu.prg2.starvera.cat_up.persistence;

import fi.jyu.prg2.starvera.cat_up.model.Cat;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;

import java.io.IOException;
import java.util.List;

public interface CatRepository {
    List<Cat> load() throws RepositoryException, IOException;

    void save(List<Cat> preferences) throws RepositoryException, IOException;
}
