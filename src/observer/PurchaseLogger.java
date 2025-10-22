package observer;

import model.Travel;
import java.util.List;

// A Concrete Observer that logs successful purchase events.
public class PurchaseLogger implements PurchaseObserver {

    @Override
    public void onPurchase(List<String> seatNumbers, List<String> genders, Travel travel) {
        // Prints details of the purchase to the console.
        System.out.println("SATIN ALMA LOGU:");
        System.out.println("Yolculuk: " + travel.getOrigin() + " ➜ " + travel.getDestination());
        System.out.println("Tarih: " + travel.getDate() + ", Saat: " + travel.getClock());
        System.out.println("Koltuklar: " + seatNumbers);
        System.out.println("Cinsiyetler: " + genders);
        System.out.println("--------------------------------------");
    }
}