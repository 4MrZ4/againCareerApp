package careerapp;
/** qualifications such as this course bsc software engineering */
public class Qualification {
    private final String title;
    private final String institution;
    private final String level;

    public Qualification (String title, String institution, String level){
        this.title = title;
        this. institution = institution;
        this.level = level;
    }
    public String getTitle() {return title;}

    public String getInstitution() {
        return institution;
    }
    public String getLevel() { return level; }
}
