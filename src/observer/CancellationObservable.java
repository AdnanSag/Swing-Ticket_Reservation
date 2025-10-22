package observer;

import model.Travel;
import java.util.ArrayList;
import java.util.List;

// The Observable (or Subject) for cancellation events.
public class CancellationObservable {
    // A list to hold all registered observers.
    private final List<CancellationObserver> observers = new ArrayList<>();

    // Allows new observers to register.
    public void addObserver(CancellationObserver observer) {
        observers.add(observer);
    }

    // Notifies all registered observers about the cancellation event.
    public void notifyObservers(List<String> seatNumbers, List<String> genders, Travel travel) {
        for (CancellationObserver observer : observers) {
            observer.onCancel(seatNumbers, genders, travel);
        }
    }
}