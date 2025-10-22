package strategy;

// The Strategy Interface.
// It defines a common method for all pricing algorithms, allowing them
// to be used interchangeably.
public interface PricingStrategy {

    double calculatePrice(double basePrice, boolean isSingleSeat);
}