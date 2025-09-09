package entiti;

public class UserEntiti {
    private String username;
    private String password;

    public UserEntiti(String username, String password) {
        this.username = username;
        this.password = password;
    }


    public String toString() {
        return "UserEntiti{" +
                "username='" + username + '\'' +
                ",password='" + password + '\'' +
                '}';

    }
}
