package pojo;

public class UserPayload {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    private String name;

    public String getEmail() {
        return email;
    }

    private String email;

    public UserPayload(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // getters & setters
}
