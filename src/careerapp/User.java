package careerapp;

/** abstract parent class for everyone who can log in. */
public abstract class User {
    private int userId;
    private final String username;
    private final String passwordHash;
    private final String salt;
    private final Role role;

    protected User(int userId, String username, String passwordHash, String salt, Role role) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.salt = salt;
        this.role = role;
    }

    public abstract String getDashboardName();

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getSalt() { return salt; }
    public Role getRole() { return role; }
}