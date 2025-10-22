package model;

// Represents a Passenger user, inheriting from the base User class.
public class Passenger extends User {
    public Passenger(String userName, String password) {
        super(userName, password);
    }

    // Implements the abstract method to specify the role as "PASSENGER".
    @Override
    public String getRole() {
        return "PASSENGER";
    }
}