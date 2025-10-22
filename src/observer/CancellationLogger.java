package observer;

import model.Travel;
import java.util.List;

// A Concrete Observer that logs cancellation events to the console.
public class CancellationLogger implements CancellationObserver {
    @Override
    public void onCancel(List<String> seatNumbers, List<String> genders, Travel travel) {
        // Prints details of the cancelled booking.
        System.out.println("IPTAL LOGU:");
        System.out.println("Yolculuk: " + travel.getOrigin() + " ➜ " + travel.getDestination());
        System.out.println("Tarih: " + travel.getDate() + ", Saat: " + travel.getClock());
        System.out.println("Iptal Edilen Koltuklar: " + seatNumbers);
        System.out.println("Cinsiyetler: " + genders);
        System.out.println("--------------------------------------");
    }
}