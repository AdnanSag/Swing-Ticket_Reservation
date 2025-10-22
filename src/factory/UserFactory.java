package factory;

import model.*;

// This factory centralizes the creation of different User objects.
public class UserFactory {

    public static User createUser(String type, String userName, String password){
        // Ensure no parameters are null to prevent errors.
        if (type == null || userName == null || password == null){
            throw new NullPointerException("User feature cannot be null!");
        }

        // Use a switch statement to create the appropriate user instance.
        switch (type.toUpperCase()){
            case "PASSENGER" -> {
                return new Passenger(userName, password);
            }
            case "ADMIN" -> {
                return new Admin(userName, password);
            }
            // If the type is not recognized, throw an exception.
            default -> {
                throw new IllegalArgumentException("Unknown type: "+type) ;
            }
        }
    }
}