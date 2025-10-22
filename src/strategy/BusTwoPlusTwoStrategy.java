package strategy;

// A Concrete Strategy for "2+2" layout buses.
public class BusTwoPlusTwoStrategy implements PricingStrategy {
    // This strategy has no special pricing rules and returns the base price.
    @Override
    public double calculatePrice(double basePrice, boolean isSingleSeat) {
        return basePrice;
    }
}