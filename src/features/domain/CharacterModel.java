package features.domain;

public class CharacterModel {
    private String id;
    private String name;
    private String ages;
    private String raza;
    private String afiliation;

    public CharacterModel(String id, String name, String ages, String raza, String afiliation) {
        this.id = id;
        this.name = name;
        this.ages = ages;
        this.raza = raza;
        this.afiliation = afiliation;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAges() {
        return ages;
    }

    public void setAges(String ages) {
        this.ages = ages;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getAfiliation() {
        return afiliation;
    }

    public void setAfiliation(String afiliation) {
        this.afiliation = afiliation;
    }
}
