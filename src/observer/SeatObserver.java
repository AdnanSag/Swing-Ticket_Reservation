package observer;

import model.Travel;

// The Observer Interface for seat reservation events.
public interface SeatObserver {

    void update(int seatNumber, String gender, Travel travel);
}