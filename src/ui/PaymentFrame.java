package ui;

import model.Passenger;
import model.Travel;
import observer.PurchaseLogger;
import observer.PurchaseObservable;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class PaymentFrame extends JFrame {
    private JPanel container;
    private JLabel lbl_title;
    private JTextField fld_name;
    private JTextField fld_cart_no;
    private JTextField fld_month;
    private JTextField fld_cvv;
    private JLabel lbl_name;
    private JLabel lbl_card_no;
    private JLabel lbl_date;
    private JLabel lbl_cvv;
    private JTextField fld_year;
    private JButton btn_payment;
    private JLabel lbl_balance;
    private Passenger passenger;
    private Travel travel;
    private List<String> selectedSeats;
    private List<String> genders;

    private PurchaseObservable purchaseObservable = new PurchaseObservable();

    public PaymentFrame(Passenger passenger, Travel travel, double price, List<String> selectedSeats, List<String> genders) {
        this.passenger = passenger;
        this.travel = travel;
        this.selectedSeats = selectedSeats;
        this.genders = genders;

        setTitle("Ödeme Ekranı");
        setContentPane(container);
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        lbl_balance.setText(price + " TL");

        fld_month.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (fld_month.getText().equals("Ay")) {
                    fld_month.setText("");
                    fld_month.setForeground(Color.BLACK);
                }
            }
        });

        fld_year.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (fld_year.getText().equals("Yıl")) {
                    fld_year.setText("");
                    fld_year.setForeground(Color.BLACK);
                }
            }
        });

        purchaseObservable.addObserver(new PurchaseLogger()); //Observer eklendi.

        btn_payment.addActionListener(this::payment);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void payment(ActionEvent e) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("bookings.txt", true))) {
            for (int i = 0; i < selectedSeats.size(); i++) {
                String seat = selectedSeats.get(i);
                String gender = (genders != null && i < genders.size()) ? genders.get(i) : "-";

                String line = passenger.getUserName().trim() + "," +
                        travel.getId().trim() + "," +
                        seat + "," +
                        gender;
                bw.write(line);
                bw.newLine();
            }

        } catch (IOException ex) {
            System.out.println("Dosyaya yazarken hata oluştu: " + ex.getMessage());
        }

        purchaseObservable.notifyObservers(selectedSeats, genders, travel);//Observer tetiklendi.

        new TravelSelectionFrame(passenger);
        dispose();
    }
}
