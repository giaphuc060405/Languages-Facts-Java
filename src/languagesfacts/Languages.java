public class Languages {
    public record Header(String name, String tagline, int year) {}
    private Header header;
    private int id;
    private String overview;
    private String[] popular_applications;
    private String suitable_for;
    private String[] career_paths;
    private String difficulty;

    public Languages() {}

    public Header getHeader() {
        return header;
    }

    public int getId() {
        return id;
    }

    public String getOverview() {
        return overview;
    }

    public String[] getPopular_applications() {
        return popular_applications;
    }

    public String getSuitable_for() {
        return suitable_for;
    }

    public String[] getCareer_paths() {
        return career_paths;
    }

    public String getDifficulty() {
        return difficulty;
    }

}
