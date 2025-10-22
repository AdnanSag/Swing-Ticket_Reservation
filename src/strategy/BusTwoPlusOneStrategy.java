package strategy;

// A Concrete Strategy for "2+1" layout buses.
public class BusTwoPlusOneStrategy implements PricingStrategy {
    // This strategy applies a surcharge for single seats.
    @Override
    public double calculatePrice(double basePrice, boolean isSingleSeat) {
        // If the seat is a single seat, add 25 to the base price. Otherwise, return the base price.
        return isSingleSeat ? basePrice + 25 : basePrice;
    }
}