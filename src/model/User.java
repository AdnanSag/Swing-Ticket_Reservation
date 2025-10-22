package model;

// Abstract base class for all user types in the system.
public abstract class User {
    private String userName;
    private String password;

    public User(String userName, String password){
        this.userName = userName;
        this.password = password;
    }

    // Checks if the provided credentials match the user's credentials.
    public boolean checkUser(String inputUserName, String inputPassword){
        return this.password.equals(inputPassword) && this.userName.equals(inputUserName) ;
    }

    // Abstract method to be implemented by subclasses to return the user's role as a String.
    public abstract String getRole();

    // Standard getters and setters for user properties.
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}