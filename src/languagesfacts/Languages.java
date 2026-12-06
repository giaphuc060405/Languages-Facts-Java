public class Languages {
    private String id;
    private Object header;
    private String overview;
    private String[] popular_application;
    private String suitable_for;
    private String[] career_paths;
    private String difficulty;

    public Languages(String id, Object header, String overview, String[] popular_application, String suitable_for, String[] career_paths, String difficulty) {
        this.id = id;
        this.header = header;
        this.overview = overview;
        this.popular_application = popular_application;
        this.suitable_for = suitable_for;
        this.career_paths = career_paths;
        this.difficulty = difficulty;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Object getHeader() {
        return header;
    }

    public void setHeader(Object header) {
        this.header = header;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String[] getPopular_application() {
        return popular_application;
    }

    public void setPopular_application(String[] popular_application) {
        this.popular_application = popular_application;
    }

    public String getSuitable_for() {
        return suitable_for;
    }

    public void setSuitable_for(String suitable_for) {
        this.suitable_for = suitable_for;
    }

    public String[] getCareer_paths() {
        return career_paths;
    }

    public void setCareer_paths(String[] career_paths) {
        this.career_paths = career_paths;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
