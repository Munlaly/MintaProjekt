package edu.uhub.suma.backend.model;

public class User extends BaseEntity {
    private String username;
    private String password;

    public String getUsername() {
        return username;
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public User() {
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "uuid" + getUid() +
                "id" + getId() +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
