package observer;

import model.Travel;
import java.util.List;

// The Observer Interface for cancellation events.
public interface CancellationObserver {

    void onCancel(List<String> seatNumbers, List<String> genders, Travel travel);
}