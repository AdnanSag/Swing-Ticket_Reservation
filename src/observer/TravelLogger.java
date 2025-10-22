package observer;

// A Concrete Observer that logs travel management events.
public class TravelLogger implements TravelObserver {

    @Override
    public void onTravelAdded(String travelId) {
        // Logs a message indicating a new journey was added.
        System.out.println("[LOG] Yeni sefer eklendi: " + travelId);
    }

    @Override
    public void onTravelDeleted(String travelId) {
        // Logs a message indicating a journey was deleted.
        System.out.println("[LOG] Sefer silindi: " + travelId);
    }
}