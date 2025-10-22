package observer;

import model.Travel;
import java.util.List;

// The Observer Interface for purchase events.
public interface PurchaseObserver {

    void onPurchase(List<String> seatNumbers, List<String> genders, Travel travel);
}