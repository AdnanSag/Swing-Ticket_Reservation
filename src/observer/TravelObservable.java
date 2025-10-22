package observer;

import java.util.ArrayList;
import java.util.List;

// The Observable (or Subject) for travel management events.
public class TravelObservable {
    private final List<TravelObserver> observers = new ArrayList<>();

    // Allows new observers to register.
    public void addObserver(TravelObserver observer) {
        observers.add(observer);
    }

    // Notifies observers when a travel journey is added.
    public void notifyTravelAdded(String travelId) {
        for (TravelObserver observer : observers) {
            observer.onTravelAdded(travelId);
        }
    }

    // Notifies observers when a travel journey is deleted.
    public void notifyTravelDeleted(String travelId) {
        for (TravelObserver observer : observers) {
            observer.onTravelDeleted(travelId);
        }
    }
}