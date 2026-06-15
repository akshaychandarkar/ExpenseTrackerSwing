public class User {
    private String username;
    private String password;
    private String email;
    private String fullName;

    public User(String username, String password, String email, String fullName) { // Assigning constructor parameters to instance variables
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
}