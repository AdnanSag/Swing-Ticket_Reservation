package factory;

import strategy.*;

// This factory centralizes the creation of different PricingStrategy objects.
public class StrategyFactory {


    public static PricingStrategy getBusStrategy(String busType) {
        return switch (busType) {
            case "2+1" -> new BusTwoPlusOneStrategy();
            case "2+2" -> new BusTwoPlusTwoStrategy();
            default -> throw new IllegalArgumentException("Invalid bus type: " + busType);
        };
    }


    public static PricingStrategy getPlaneStrategyBySeatNumber(int seatNumber) {
        if (seatNumber >= 1 && seatNumber <= 18) {
            // Business Class
            return new PlaneBusinessStrategy();
        } else if (seatNumber >= 19 && seatNumber <= 42) {
            // Premium Class
            return new PlanePremiumStrategy();
        } else if (seatNumber >= 43 && seatNumber <= 90) {
            // Economy Class
            return new PlaneEconomyStrategy();
        } else {
            throw new IllegalArgumentException("Invalid seat number: " + seatNumber);
        }
    }
}