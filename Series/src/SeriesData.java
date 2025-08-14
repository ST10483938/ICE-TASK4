public class SeriesData {
    private String id;
    private String name;
    private String ageRestriction;
    private String episodes;

    public SeriesData(String id, String name, String ageRestriction, String episodes) {
        this.id = id;
        this.name = name;
        this.ageRestriction = ageRestriction;
        this.episodes = episodes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAgeRestriction(String ageRestriction) {
        this.ageRestriction = ageRestriction;
    }
    public void setEpisodes(String episodes) {
        this.episodes = episodes;
    }
}
