public class Languages {
    public record Header(String name, String tagline, int year) {};
    private Header header;
    private int id;
    private String overview;
    private String[] popular_applications;
    private String suitable_for;
    private String[] career_paths;
    private String difficulty;

    public Languages() {}

    public Languages(Header header, int id, String overview, String[] popular_applications, String suitable_for, String[] career_paths, String difficulty) {
        this.header = header;
        this.id = id;
        this.overview = overview;
        this.popular_applications = popular_applications;
        this.suitable_for = suitable_for;
        this.career_paths = career_paths;
        this.difficulty = difficulty;
    }

    public Header getHeader() {
        return header;
    }

    public void setHeader(Header header) {
        this.header = header;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String[] getPopular_applications() {
        return popular_applications;
    }

    public void setPopular_applications(String[] popular_applications) {
        this.popular_applications = popular_applications;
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
