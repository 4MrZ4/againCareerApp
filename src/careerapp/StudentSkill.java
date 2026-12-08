package careerapp;
/** pairs a skill with a students proficiency rating */
public class StudentSkill {
    public static final int MIN_RATING = 1;
    public static final int MAX_RATING = 5;

    private final Skill skill;
    private int rating;

    public StudentSkill(Skill skill, int rating) {
        this.skill = skill;
        this.rating = rating;
    }
    public Skill getSkill() {return skill;}
    public int getRating() {return rating;}
    public void setRating(int rating) {this.rating = rating;}
}
