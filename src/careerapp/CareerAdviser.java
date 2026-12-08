package careerapp;

/** A career adviser who manages careersokay */
public class CareerAdviser extends User {

    public CareerAdviser(int userId, String username, String passwordHash, String salt) {
        super(userId, username, passwordHash, salt, Role.CAREER_ADVISER);
    }

    @Override
    public String getDashboardName() {
        return "AdviserDashboard";
    }
}