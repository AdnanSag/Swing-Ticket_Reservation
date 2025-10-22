package observer;

import model.Travel;
import java.util.ArrayList;
import java.util.List;

// The Observable (or Subject) for seat reservation events.
public class SeatObservable {
    private final List<SeatObserver> observers = new ArrayList<>();

    // Allows new observers to register.
    public void addObserver(SeatObserver observer) {
        observers.add(observer);
    }

    // Notifies all registered observers about the seat reservation event.
    public void notifyObservers(int seatNumber, String gender, Travel travel) {
        for (SeatObserver observer : observers) {
            observer.update(seatNumber, gender, travel);
        }
    }
}