package strategy;

// A Concrete Strategy for Economy Class plane seats.
public class PlaneEconomyStrategy implements PricingStrategy {
    // This is the default strategy for planes; it returns the base price.
    @Override
    public double calculatePrice(double basePrice, boolean isSingleSeat) {
        return (int) basePrice;
    }
}