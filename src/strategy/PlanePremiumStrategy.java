package strategy;

// A Concrete Strategy for Premium Class plane seats.
public class PlanePremiumStrategy implements PricingStrategy {
    // This strategy calculates the price by multiplying the base (economy) price by 1.8.
    @Override
    public double calculatePrice(double basePrice, boolean isSingleSeat) {
        return (int) (basePrice * 1.8);
    }
}