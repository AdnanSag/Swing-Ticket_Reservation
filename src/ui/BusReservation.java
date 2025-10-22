package ui;

import helper.Helper;
import model.Passenger;
import model.Travel;
import strategy.PricingStrategy;
import factory.StrategyFactory;
import observer.SeatLogger;
import observer.SeatObservable;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.List;

public class BusReservation extends JFrame {
    private JPanel container;
    private JLabel lbl_single_info;
    private JLabel lbl_clock;
    private JLabel lbl_destination;
    private JLabel lbl_price;
    private JButton btn_empty;
    private JButton btn_full_man;
    private JButton btn_full_girl;
    private JButton btn_selected_seat;
    private JButton btn_confirm;
    private JScrollPane scrl_pane;
    private JLabel lbl_empty_seat;
    private JLabel lbl_full_man;
    private JLabel lbl_full_girl;
    private JLabel lbl_selected_seat;
    private JLabel lbl_cancel;
    private JLabel lbl_sun;
    private JLabel lbl_date;

    private JButton btn_1, btn_2, btn_3, btn_4, btn_5, btn_6, btn_7, btn_8, btn_9, btn_10;
    private JButton btn_11, btn_12, btn_13, btn_14, btn_15, btn_16, btn_17, btn_18, btn_19, btn_20;
    private JButton btn_21, btn_22, btn_23, btn_24, btn_25, btn_26, btn_27, btn_28, btn_29, btn_30;
    private JButton btn_31, btn_32, btn_33, btn_34, btn_35, btn_36, btn_37, btn_38, btn_39, btn_40;
    private JButton btn_41, btn_42, btn_43, btn_44, btn_45, btn_46, btn_47, btn_48;

    private final Map<JButton, Boolean> seatSelectedMap = new HashMap<>();
    private final Map<JButton, String> seatGenderMap = new HashMap<>();
    private final List<JButton> allSeats = new ArrayList<>();

    private double seatPrice;
    private int selectedCount = 0;
    private double totalPrice;
    private Passenger passenger;

    private String busType;
    private Travel travel;

    private PricingStrategy pricingStrategy;

    private SeatObservable seatObservable = new SeatObservable();

    /* Bu constructor artık kullanılmıyor ama aradaki farklar görülebilsin diye yorum satırına alınmıştır!

    public BusReservation(String type) {
        setContentPane(container);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Otobüs Rezervasyon");
        setSize(750, 800);
        setLocationRelativeTo(null);
        this.busType = type;

        Collections.addAll(allSeats, btn_1, btn_2, btn_3, btn_4, btn_5, btn_6, btn_7, btn_8, btn_9, btn_10,
                btn_11, btn_12, btn_13, btn_14, btn_15, btn_16, btn_17, btn_18, btn_19, btn_20,
                btn_21, btn_22, btn_23, btn_24, btn_25, btn_26, btn_27, btn_28, btn_29, btn_30,
                btn_31, btn_32, btn_33, btn_34, btn_35, btn_36, btn_37, btn_38, btn_39, btn_40,
                btn_41, btn_42, btn_43, btn_44, btn_45, btn_46, btn_47, btn_48);

        List<JButton> hiddenButtons = Arrays.asList(btn_2, btn_6, btn_10, btn_14, btn_18, btn_22, btn_26, btn_30, btn_34, btn_38, btn_42, btn_46);
        if (type.equals("2+1")) {
            for (JButton b : hiddenButtons) b.setVisible(false);
        } else if (!type.equals("2+2")) {
            JOptionPane.showMessageDialog(this, "Hatalı otobüs tipi girildi!");
            throw new InputMismatchException("Wrong form of bus type!");
        }

        for (JButton seat : allSeats) {
            if (seat != null) {
                seat.setBackground(COLOR_EMPTY);
                seatSelectedMap.put(seat, false);
                seat.addActionListener(e -> toggleSeat(seat));
            }
        }

        btn_confirm.addActionListener(this::confirmReservation);
        updateSummary();
        setVisible(true);
    }

     */


    public BusReservation(Travel travel, Passenger passenger) {
        this.travel = travel;
        this.passenger = passenger;
        setContentPane(container);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Otobüs Rezervasyon");
        setSize(750, 800);
        setLocationRelativeTo(null);
        this.busType = travel.getType();

        //Observer ekleme
        seatObservable.addObserver(new SeatLogger());

        Collections.addAll(allSeats, btn_1, btn_2, btn_3, btn_4, btn_5, btn_6, btn_7, btn_8, btn_9, btn_10,
                btn_11, btn_12, btn_13, btn_14, btn_15, btn_16, btn_17, btn_18, btn_19, btn_20,
                btn_21, btn_22, btn_23, btn_24, btn_25, btn_26, btn_27, btn_28, btn_29, btn_30,
                btn_31, btn_32, btn_33, btn_34, btn_35, btn_36, btn_37, btn_38, btn_39, btn_40,
                btn_41, btn_42, btn_43, btn_44, btn_45, btn_46, btn_47, btn_48);

        List<JButton> hiddenButtons = Arrays.asList(btn_2, btn_6, btn_10, btn_14, btn_18, btn_22, btn_26, btn_30, btn_34, btn_38, btn_42, btn_46);

        //Önceki hali
        /*
        if (busType.equals("2+1")) {
            for (JButton button : hiddenButtons) button.setVisible(false);
            allSeats.removeAll(hiddenButtons); // YuKe: her zaman 48 seçilebilir koltuk yerine tipe göre dinamik hale getirilmiş şekilde güncellenmiştir.
            this.pricingStrategy = new BusTwoPlusOneStrategy(); // E: strategy pattern'e uygun olacak şekilde güncellenmiştir.
        } else if (busType.equals("2+2")) {
            this.pricingStrategy = new BusTwoPlusTwoStrategy(); // E: strategy pattern'e uygun olacak şekilde güncellenmiştir.
        } else {
            JOptionPane.showMessageDialog(this, "Hatalı otobüs tipi girildi!");
            throw new InputMismatchException("Wrong form of bus type!");
        }*/

        //StrategyFactory sonraki hali
        if (busType.equals("2+1")) {
            for (JButton button : hiddenButtons) button.setVisible(false);
            allSeats.removeAll(hiddenButtons);
        } else if (!busType.equals("2+2")) {
            JOptionPane.showMessageDialog(this, "Hatalı otobüs tipi girildi!");
            throw new InputMismatchException("Wrong form of bus type!");
        }

        // StrategyFactory entegrasyonu
        this.pricingStrategy = StrategyFactory.getBusStrategy(busType);


        for (JButton seat : allSeats) {
            if (seat != null) {
                seatSelectedMap.put(seat, false);
                seat.addActionListener(e -> toggleSeat(seat));
            }
        }

        btn_confirm.addActionListener(this::confirmReservation);
        updateSummary();

        //setVisible'a kadar eklemeler YuKe tarafından yapılmıştır.

        lbl_clock.setText(travel.getClock());
        lbl_date.setText("Sefer " + travel.getDate() + " tarihinde yapılacaktır.");
        lbl_destination.setText(travel.getOrigin() + " Otogarı ➔ " + travel.getDestination() + " Otogarı");
        seatPrice = travel.getPrice(); // seatPrice sabit olmaktan dinamik hale getirilmiştir.
        loadExistingBookings();

        setVisible(true);
    }

    private void loadExistingBookings() {
        try (BufferedReader reader = new BufferedReader(new FileReader("bookings.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) continue;

                String bookingPassenger = parts[0].trim();
                String bookingTravelId = parts[1].trim();
                int seatNumber = Integer.parseInt(parts[2].trim());
                String gender = parts[3].trim();

                if (travel.getId().equals(bookingTravelId)) {
                    JButton seatBtn = getSeatButton(seatNumber);
                    if (seatBtn != null) {
                        if (gender.equalsIgnoreCase("Kadın")) {
                            seatBtn.setBackground(Helper.COLOR_WOMAN);
                            seatGenderMap.put(seatBtn, "Kadın");
                        } else {
                            seatBtn.setBackground(Helper.COLOR_MAN);
                            seatGenderMap.put(seatBtn, "Erkek");
                        }
                        seatBtn.setEnabled(false);
                    }
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Rezervasyonlar yüklenirken hata oluştu: " + e.getMessage());
        }
    }


    private void toggleSeat(JButton seat) {
        boolean isSelected = seatSelectedMap.get(seat);
        if (isSelected) {
            seat.setBackground(Helper.COLOR_EMPTY);
            seatSelectedMap.put(seat, false);
            selectedCount--;
            lbl_selected_seat.setText("Seçili Koltuk: -");
        } else {
            seat.setBackground(Helper.COLOR_SELECTED);
            seatSelectedMap.put(seat, true);
            selectedCount++;
            lbl_selected_seat.setText("Seçili Koltuk: " + seat.getText());
        }
        updateSummary();
    }


    private void confirmReservation(ActionEvent e) {
        List<JButton> selectedSeats = new ArrayList<>();

        for (Map.Entry<JButton, Boolean> entry : seatSelectedMap.entrySet()) {
            if (entry.getValue()) {
                selectedSeats.add(entry.getKey());
            }
        }

        Map<JButton, String> tempGenderMap = new HashMap<>();

        for (JButton seat : selectedSeats) {
            Object[] options = {"Erkek", "Kadın"};
            int choice = JOptionPane.showOptionDialog(this, seat.getText() + " numaralı koltuk için cinsiyet seçin:",
                    "Cinsiyet Seçimi", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, options, options[0]);

            if (choice == JOptionPane.CLOSED_OPTION) return;

            String gender = (choice == 0) ? "Erkek" : "Kadın";
            tempGenderMap.put(seat, gender); // henüz kesinleştirmedik
        }

        // Kontrol: seçilen koltukların komşuları önceden rezerve edildiyse, cinsiyet uyumunu kontrol et
        for (Map.Entry<JButton, String> entry : tempGenderMap.entrySet()) {
            JButton seat = entry.getKey();
            String gender = entry.getValue();

            JButton adjacent = findAdjacentSeat(seat);
            if (adjacent != null && !adjacent.isEnabled()) {
                String adjacentGender = seatGenderMap.get(adjacent);
                if (adjacentGender != null && !gender.equals(adjacentGender)) {
                    JOptionPane.showMessageDialog(this,
                            "Rezerve edilmiş koltukların yanına farklı cinsiyette oturulamaz.",
                            "Uyarı", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }
        }

        for (Map.Entry<JButton, String> entry : tempGenderMap.entrySet()) {
            JButton seat = entry.getKey();
            String gender = entry.getValue();


            seat.setBackground(gender.equals("Erkek") ? Helper.COLOR_MAN : Helper.COLOR_WOMAN);
            seat.setEnabled(false);
            seatSelectedMap.put(seat, false);
            seatGenderMap.put(seat, gender);

            //Observer tetikleniyor.
            seatObservable.notifyObservers(Integer.parseInt(seat.getText()), gender, travel);
        }


        if (selectedSeats.isEmpty()){
            JOptionPane.showMessageDialog(this,"Herhangi bir koltuk seçimi yapılmadı!");
            return;
        }

        JOptionPane.showMessageDialog(this, "Ödeme ekranına yönlendiriliyorsunuz!");
        for (Window w : Window.getWindows()) {
            w.dispose();
        }
        List<String> selectedSeatNumbers = new ArrayList<>();
        List<String> selectedGenders = new ArrayList<>();
        for (Map.Entry<JButton, String> entry : tempGenderMap.entrySet()) {
            selectedSeatNumbers.add(entry.getKey().getText());
            selectedGenders.add(entry.getValue());
        }
        new PaymentFrame(passenger, travel, totalPrice, selectedSeatNumbers, selectedGenders);

        updateSummary();
    }


    private void updateSummary() {
        totalPrice = 0;
        int reserved = 0;
        for (JButton seat : allSeats) {
            if (!seat.isEnabled()) reserved++;
        }

        for (Map.Entry<JButton, Boolean> entry : seatSelectedMap.entrySet()) {
            if (entry.getValue()) {
                JButton seat = entry.getKey();
                int seatNumber = Integer.parseInt(seat.getText());
                boolean isSingleSeat = (busType.equals("2+1") && isSingleSeat(seatNumber));
                totalPrice += pricingStrategy.calculatePrice(seatPrice, isSingleSeat); //Strategy çağırıldı.
            }
        }

        int available = allSeats.size() - reserved;
        lbl_empty_seat.setText("Boş Koltuk Sayısı: " + available);
        lbl_price.setText("Toplam Tutar: " + totalPrice + "₺");
    }

    private boolean isSingleSeat(int seatNumber) {
        return (seatNumber - 1) % 4 == 0;
    }

    private JButton findAdjacentSeat(JButton seat) {
        String name = seat.getText();
        try {
            int num = Integer.parseInt(name);
            if (busType.equals("2+2")) {
                if (num % 2 == 0) return getSeatButton(num - 1);
                else return getSeatButton(num + 1);
            } else if (busType.equals("2+1")) {
                if (!isSingleSeat(num)) {
                    return getSeatButton(num % 4 == 3 ? num + 1 : num - 1);
                    //Yaptığım değişikliklerden sonra '2+1' için aşağıda yorum satırına aldığım kısım hatalıydı onu çalışan hale getirdim.
                    // return getSeatButton(num % 4 == 2 ? num - 1 : num + 1);
                }
            }
        } catch (NumberFormatException ignored) {
        }
        return null;
    }

    private JButton getSeatButton(int number) {
        for (JButton btn : allSeats) {
            if (btn != null && btn.getText().equals(String.valueOf(number))) {
                return btn;
            }
        }
        return null;
    }
}
