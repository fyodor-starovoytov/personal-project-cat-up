package fi.jyu.prg2.starvera.cat_up.model;

public class Cat {
    public static final Cat DEFAULT = new Cat("Luca", CatPreferences.DEFAULT);

    private String name;
    private final CatPreferences catPreferences;

    public Cat(String name, CatPreferences catPreferences){
        this.name = name;
        this.catPreferences = catPreferences;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public CatPreferences getCatPreferences() {
        return catPreferences;
    }
}
