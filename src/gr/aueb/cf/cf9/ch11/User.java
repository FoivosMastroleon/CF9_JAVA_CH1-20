package gr.aueb.cf.cf9.ch11;

public class User {
    private long id;
    private String firstname;
    private String lastname;
    private String username;
    private String password;
    private boolean isActive;

    public User() {

    }

    public User(long id, String firstname, String lastname, String username, String password, boolean isActive) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.username = username;
        this.password = password;
        this.isActive = isActive;
    }

    public void setId(long id) {
        this.id = id;
    }

}
