package observer;

// The Observer Interface for travel management events.
public interface TravelObserver {
    // Called when a new travel journey is added by an admin.
    void onTravelAdded(String travelId);

    // Called when a travel journey is deleted by an admin.
    void onTravelDeleted(String travelId);
}