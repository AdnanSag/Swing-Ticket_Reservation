package model;

// Represents an Administrator user, inheriting from the base User class.
public class Admin extends User {
    public Admin(String userName, String password) {
        super(userName, password);
    }

    // Implements the abstract method to specify the role as "ADMIN".
    @Override
    public String getRole() {
        return "ADMIN";
    }
}