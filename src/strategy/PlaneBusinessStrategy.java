package strategy;

// A Concrete Strategy for Business Class plane seats.
public class PlaneBusinessStrategy implements PricingStrategy {
    // This strategy calculates the price by multiplying the base (economy) price by 4.
    @Override
    public double calculatePrice(double basePrice, boolean isSingleSeat) {
        return (int) (basePrice * 4);
    }
}