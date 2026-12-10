package fi.jyu.prg2.starvera.cat_up.model;

public class Cat {
    public static final Cat DEFAULT = new Cat("Luca", CatPreferences.DEFAULT);

    private String name;
    private CatPreferences catPreferences;

    public Cat(String name, CatPreferences catPreferences){
        this.name = name;
        this.catPreferences = new CatPreferences(catPreferences.getColour(), catPreferences.getFontName());
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setCatPreferences(CatPreferences catPreferences){
        this.catPreferences = catPreferences;
    }

    public CatPreferences getCatPreferences() {
        return catPreferences;
    }
}
