package observer;

import model.Travel;

// A Concrete Observer that logs seat reservation details.
public class SeatLogger implements SeatObserver {

    @Override
    public void update(int seatNumber, String gender, Travel travel) {
        // Prints details of the seat reservation to the console.
        System.out.println("REZERVASYON LOGU:");
        System.out.println("Yolculuk: " + travel.getOrigin() + " ➜ " + travel.getDestination());
        System.out.println("Tarih: " + travel.getDate() + ", Saat: " + travel.getClock());
        System.out.println("Koltuk No: " + seatNumber + ", Cinsiyet: " + gender);
        System.out.println("--------------------------------------");
    }
}