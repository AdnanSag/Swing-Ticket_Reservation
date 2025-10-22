package ui;

import factory.StrategyFactory;
import helper.Helper;
import model.Passenger;
import model.Travel;
import strategy.PricingStrategy;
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

public class PlaneReservation2 extends JFrame {
    private JPanel container;
    private JScrollPane scrl_pane;

    private JLabel lbl_clock, lbl_price, lbl_destination, lbl_date;
    private JLabel lbl_business_price, lbl_premium_price, lbl_eco_price;
    private JLabel lbl_business, lbl_premium, lbl_eco;
    private JLabel lbl_selected_seat, lbl_full, lbl_cancel, lbl_sun;

    private JButton btn_confirm, btn_business, btn_premium, btn_eco, btn_selected_seat, btn_full;

    private JButton btn_1, btn_2, btn_3, btn_4, btn_5, btn_6, btn_7, btn_8, btn_9, btn_10;
    private JButton btn_11, btn_12, btn_13, btn_14, btn_15, btn_16, btn_17, btn_18, btn_19, btn_20;
    private JButton btn_21, btn_22, btn_23, btn_24, btn_25, btn_26, btn_27, btn_28, btn_29, btn_30;
    private JButton btn_31, btn_32, btn_33, btn_34, btn_35, btn_36, btn_37, btn_38, btn_39, btn_40;
    private JButton btn_41, btn_42, btn_43, btn_44, btn_45, btn_46, btn_47, btn_48, btn_49, btn_50;
    private JButton btn_51, btn_52, btn_53, btn_54, btn_55, btn_56, btn_57, btn_58, btn_59, btn_60;
    private JButton btn_61, btn_62, btn_63, btn_64, btn_65, btn_66, btn_67, btn_68, btn_69, btn_70;
    private JButton btn_71, btn_72, btn_73, btn_74, btn_75, btn_76, btn_77, btn_78, btn_79, btn_80;
    private JButton btn_81, btn_82, btn_83, btn_84, btn_85, btn_86, btn_87, btn_88, btn_89, btn_90;
    private JLabel lbl_empty_seat;

    private double economyPrice;
    private double totalPrice;
    private List<JButton> allSeats = new ArrayList<>();
    private final Map<JButton, Boolean> seatSelectedMap = new HashMap<>();
    private int selectedCount = 0;
    private Passenger passenger;
    private Travel travel;

    private final SeatObservable seatObservable = new SeatObservable();

    public PlaneReservation2(Travel travel, Passenger passenger) {
        this.passenger = passenger;
        this.travel = travel;
        setContentPane(container);
        setTitle("Uçak Rezervasyonu");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(750, 830);
        setLocationRelativeTo(null);
        lbl_clock.setText(travel.getClock());
        lbl_date.setText("Sefer " + travel.getDate() + " tarihinde yapılacaktır");
        lbl_destination.setText(travel.getOrigin() + " Havalimanı ➔ " + travel.getDestination() + " Havalimanı");
        economyPrice = travel.getPrice();

        seatObservable.addObserver(new SeatLogger());//Observer eklendi.

        // getDeclaredField ile dinamik koltuk tanımlamaları ve StrategyFactory ile eşleştirme
        for (int i = 1; i <= 90; i++) {
            try {
                JButton btn = (JButton) this.getClass().getDeclaredField("btn_" + i).get(this);
                if (btn != null) {
                    allSeats.add(btn);
                    seatSelectedMap.put(btn, false);
                    btn.addActionListener(e -> toggleSeat(btn));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        btn_confirm.addActionListener(this::confirmReservation);

        lbl_eco_price.setText("Economy Class(43-90): " + economyPrice + " TL");
        lbl_premium_price.setText("Premium Class(19-42): " + StrategyFactory.getPlaneStrategyBySeatNumber(19).calculatePrice(economyPrice, false) + " TL");
        lbl_business_price.setText("Business Class(1-18): " + StrategyFactory.getPlaneStrategyBySeatNumber(1).calculatePrice(economyPrice, false) + " TL");

        updateSummary();
        loadExistingBookings();
        setVisible(true);
    }

    private void loadExistingBookings() {
        try (BufferedReader reader = new BufferedReader(new FileReader("bookings.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) continue;

                String bookingTravelId = parts[1].trim();
                int seatNumber = Integer.parseInt(parts[2].trim());

                if (travel.getId().equals(bookingTravelId)) {
                    JButton seatBtn = allSeats.get(seatNumber - 1);
                    if (seatBtn != null) {
                        seatBtn.setBackground(Helper.COLOR_FULL);
                        seatBtn.setEnabled(false);
                    }
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Rezervasyonlar yüklenirken hata oluştu: " + e.getMessage());
        }
    }

    private void confirmReservation(ActionEvent e) {
        List<JButton> selectedSeats = new ArrayList<>();
        for (Map.Entry<JButton, Boolean> entry : seatSelectedMap.entrySet()) {
            if (entry.getValue()) {
                selectedSeats.add(entry.getKey());
            }
        }
        if (selectedSeats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hiç koltuk seçilmedi!", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        StringBuilder selected = new StringBuilder();
        for (JButton btn : selectedSeats) {
            selected.append(btn.getText()).append(", ");
        }
        selected.delete(selected.length() - 2, selected.length());

        String message = selectedSeats.size() == 1 ?
                "Seçilen " + selected + " numaralı koltuğu almayı onaylıyor musunuz?" :
                "Seçilen " + selected + " numaralı koltukları almayı onaylıyor musunuz?";

        int result = JOptionPane.showConfirmDialog(this, message, "Onayla", JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            for (JButton seat : selectedSeats) {
                seat.setBackground(Helper.COLOR_FULL);
                seat.setEnabled(false);
                seatSelectedMap.put(seat, false);
                int seatNumber = Integer.parseInt(seat.getText());
                seatObservable.notifyObservers(seatNumber, "-", travel); //Observer tetiklendi.
            }

            List<String> seatList = new ArrayList<>();
            for (JButton btn : selectedSeats) {
                seatList.add(btn.getText());
            }
            new PaymentFrame(passenger, travel, totalPrice, seatList, new ArrayList<>());

            updateSummary();
            dispose();
        }
    }

    private void toggleSeat(JButton seat) {
        int seatNum = Integer.parseInt(seat.getText());
        boolean isSelected = seatSelectedMap.get(seat);
        if (isSelected) {
            seat.setBackground(getDefaultColor(seatNum));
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

    private Color getDefaultColor(int seatNumber) {
        if (seatNumber >= 1 && seatNumber <= 18) return Helper.COLOR_BUSINESS;
        if (seatNumber >= 19 && seatNumber <= 42) return Helper.COLOR_PREMIUM;
        return Helper.COLOR_ECO;
    }

    private void updateSummary() {
        totalPrice = 0;
        int reserved = 0;
        for (JButton seat : allSeats) {
            if (!seat.isEnabled()) reserved++;
        }

        for (Map.Entry<JButton, Boolean> entry : seatSelectedMap.entrySet()) {
            if (entry.getValue()) {
                int seatNumber = Integer.parseInt(entry.getKey().getText());
                PricingStrategy strategy = StrategyFactory.getPlaneStrategyBySeatNumber(seatNumber);
                totalPrice += strategy.calculatePrice(economyPrice, false);
            }
        }

        int available = allSeats.size() - reserved;
        lbl_empty_seat.setText("Boş Koltuk Sayısı: " + available);
        lbl_price.setText("Toplam Tutar: " + totalPrice + "₺");
    }
}
