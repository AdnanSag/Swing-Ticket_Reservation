package observer;

import model.Travel;
import java.util.ArrayList;
import java.util.List;

// The Observable (or Subject) for purchase events.
public class PurchaseObservable {
    private final List<PurchaseObserver> observers = new ArrayList<>();

    // Allows new observers to register.
    public void addObserver(PurchaseObserver observer) {
        observers.add(observer);
    }

    // Notifies all registered observers about the purchase event.
    public void notifyObservers(List<String> seatNumbers, List<String> genders, Travel travel) {
        for (PurchaseObserver observer : observers) {
            observer.onPurchase(seatNumbers, genders, travel);
        }
    }
}