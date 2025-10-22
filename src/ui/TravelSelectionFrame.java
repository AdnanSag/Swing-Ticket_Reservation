package ui;

import model.Passenger;
import model.Travel;
import observer.CancellationLogger;
import observer.CancellationObservable;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TravelSelectionFrame extends JFrame {
    private JPanel container;
    private JLabel lbl_welcome;
    private JTabbedPane tabbed_pane;
    private JButton btn_logout;
    private JPanel pnl_bus;
    private JPanel pnl_plane;
    private JScrollPane scrl_bus;
    private JScrollPane scrl_plane;
    private JTable tbl_plane;
    private JTable tbl_bus;
    private JTextField fld_from_bus;
    private JTextField fld_to_bus;
    private JTextField fld_date_bus;
    private JButton btn_search_bus;
    private JButton btn_clear_bus;
    private JLabel lbl_from_bus;
    private JLabel lbl_to_bus;
    private JLabel lbl_date_bus;
    private JPanel pnl_filter_bus;
    private JTextField fld_from_plane;
    private JTextField fld_to_plane;
    private JTextField fld_date_plane;
    private JButton btn_search_plane;
    private JButton btn_clear_plane;
    private JLabel lbl_from_plane;
    private JLabel lbl_to_plane;
    private JLabel lbl_date_plane;
    private JPanel pnl_filter_plane;
    private JTextField fld_clock_plane;
    private JLabel lbl_clock_plane;
    private JTextField fld_clock_bus;
    private JLabel lbl_clock_bus;
    private JPanel pnl_travel;
    private JPanel pnl_filter_travel;
    private JScrollPane scrl_travel;
    private JTable tbl_travel;
    private JTextField fld_from_travel;
    private JTextField fld_to_travel;
    private JTextField fld_date_travel;
    private JTextField fld_clock_travel;
    private JButton btn_search_travel;
    private JButton btn_clean_travel;
    private Passenger passenger;

    private final observer.CancellationObservable cancellationObservable = new observer.CancellationObservable();

    public TravelSelectionFrame(Passenger passenger) {
        this.passenger = passenger;
        setContentPane(container);
        setTitle("Seyehat Paneli");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        lbl_welcome.setText("Hoşgeldin " + passenger.getUserName());

        cancellationObservable.addObserver(new CancellationLogger());//Observer eklendi.

        prepareTravelTable();
        prepareBusTable();
        preparePlaneTable();

        btn_logout.addActionListener(e -> {
            new LoginFrame();
            this.dispose();
        });

        btn_search_bus.addActionListener(e -> {
            String from = fld_from_bus.getText().trim();
            String to = fld_to_bus.getText().trim();
            String date = fld_date_bus.getText().trim();
            String clock = fld_clock_bus.getText().trim();

            DefaultTableModel busModel = (DefaultTableModel) tbl_bus.getModel();
            busModel.setRowCount(0);
            loadTravels(busModel, "Bus", from, to, date, clock);
        });

        btn_search_plane.addActionListener(e -> {
            String from = fld_from_plane.getText().trim();
            String to = fld_to_plane.getText().trim();
            String date = fld_date_plane.getText().trim();
            String clock = fld_clock_plane.getText().trim();

            DefaultTableModel planeModel = (DefaultTableModel) tbl_plane.getModel();
            planeModel.setRowCount(0);
            loadTravels(planeModel, "Plane", from, to, date, clock);
        });

        btn_clear_bus.addActionListener(e -> {
            fld_from_bus.setText("");
            fld_to_bus.setText("");
            fld_date_bus.setText("");
            fld_clock_bus.setText("");

            DefaultTableModel busModel = (DefaultTableModel) tbl_bus.getModel();
            busModel.setRowCount(0);
            loadTravels(busModel, "Bus");
        });

        btn_clear_plane.addActionListener(e -> {
            fld_from_plane.setText("");
            fld_to_plane.setText("");
            fld_date_plane.setText("");
            fld_clock_plane.setText("");

            DefaultTableModel planeModel = (DefaultTableModel) tbl_plane.getModel();
            planeModel.setRowCount(0);
            loadTravels(planeModel, "Plane");
        });

        btn_search_travel.addActionListener(e -> {
            String from = fld_from_travel.getText().trim();
            String to = fld_to_travel.getText().trim();
            String date = fld_date_travel.getText().trim();
            String clock = fld_clock_travel.getText().trim();

            DefaultTableModel travelModel = (DefaultTableModel) tbl_travel.getModel();
            travelModel.setRowCount(0);
            loadPassengerTravels(travelModel, from, to, date, clock);
        });

        btn_clean_travel.addActionListener(e -> {
            fld_from_travel.setText("");
            fld_to_travel.setText("");
            fld_date_travel.setText("");
            fld_clock_travel.setText("");

            DefaultTableModel travelModel = (DefaultTableModel) tbl_travel.getModel();
            travelModel.setRowCount(0);
            loadPassengerTravels(travelModel);
        });

        setupTableInteractionMenu(tbl_travel);

        setVisible(true);
    }
    private void prepareTravelTable() {
        DefaultTableModel travelModel = new DefaultTableModel(
                new String[]{"ID", "Nereden", "Nereye", "Tarih", "Fiyat", "Tip", "Saat", "Koltuk No"}, 0
        );
        tbl_travel.setModel(travelModel);
        tbl_travel.getTableHeader().setReorderingAllowed(false);
        tbl_travel.getColumnModel().getColumn(0).setMinWidth(0);
        tbl_travel.getColumnModel().getColumn(0).setMaxWidth(0);
        tbl_travel.getColumnModel().getColumn(0).setWidth(0);

        loadPassengerTravels(travelModel);
    }



    private void loadPassengerTravels(DefaultTableModel model) {
        try (BufferedReader bookingReader = new BufferedReader(new FileReader("bookings.txt"));
             BufferedReader travelReader = new BufferedReader(new FileReader("travels.txt"))) {

            Map<String, List<String>> userTravelSeats = new HashMap<>();
            String line;

            // 1. Kullanıcının rezervasyon yaptığı travel ID'leri ve koltuklarını topla
            while ((line = bookingReader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[0].equals(passenger.getUserName())) {
                    String travelId = parts[1];
                    String seatNo = parts[2];
                    userTravelSeats.computeIfAbsent(travelId, k -> new ArrayList<>()).add(seatNo);
                }
            }

            // 2. travels.txt'den bu ID'lere ait kayıtları oku
            while ((line = travelReader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    String id = parts[0];
                    if (userTravelSeats.containsKey(id)) {
                        String from = parts[2];
                        String to = parts[3];
                        String date = parts[4];
                        String price = parts[5];
                        String type = parts[6];
                        String clock = parts[7];

                        for (String seat : userTravelSeats.get(id)) {
                            model.addRow(new Object[]{id, from, to, date, price, type, clock, seat});
                        }
                    }
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Dosyalar okunamadı: " + e.getMessage());
        }
    }

    private void loadPassengerTravels(DefaultTableModel model, String fromFilter, String toFilter, String dateFilter, String clockFilter) {
        try (BufferedReader bookingReader = new BufferedReader(new FileReader("bookings.txt"));
             BufferedReader travelReader = new BufferedReader(new FileReader("travels.txt"))) {

            Map<String, List<String>> userTravelSeats = new HashMap<>();
            String line;

            while ((line = bookingReader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[0].equals(passenger.getUserName())) {
                    String travelId = parts[1];
                    String seatNo = parts[2];
                    userTravelSeats.computeIfAbsent(travelId, k -> new ArrayList<>()).add(seatNo);
                }
            }

            while ((line = travelReader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    String id = parts[0];
                    if (userTravelSeats.containsKey(id)) {
                        String from = parts[2];
                        String to = parts[3];
                        String date = parts[4];
                        String price = parts[5];
                        String type = parts[6];
                        String clock = parts[7];

                        boolean isMatch = true;
                        if (!fromFilter.isEmpty() && !from.toLowerCase().contains(fromFilter.toLowerCase())) isMatch = false;
                        if (!toFilter.isEmpty() && !to.toLowerCase().contains(toFilter.toLowerCase())) isMatch = false;
                        if (!dateFilter.isEmpty() && !date.contains(dateFilter)) isMatch = false;
                        if (!clockFilter.isEmpty() && !clock.contains(clockFilter)) isMatch = false;

                        if (isMatch) {
                            for (String seat : userTravelSeats.get(id)) {
                                model.addRow(new Object[]{id, from, to, date, price, type, clock, seat});
                            }
                        }
                    }
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Dosyalar okunamadı: " + e.getMessage());
        }
    }



    private void prepareBusTable() {
        DefaultTableModel busModel = new DefaultTableModel(new String[]{"ID","Nereden", "Nereye", "Tarih", "Fiyat", "Tip", "Saat"}, 0);
        tbl_bus.setModel(busModel);
        tbl_bus.getTableHeader().setReorderingAllowed(false);
        tbl_bus.getColumnModel().getColumn(0).setMinWidth(0);
        tbl_bus.getColumnModel().getColumn(0).setMaxWidth(0);
        tbl_bus.getColumnModel().getColumn(0).setWidth(0);
        loadTravels(busModel, "Bus");
        addRightClickMenu(tbl_bus, "Bus");
    }

    private void preparePlaneTable() {
        DefaultTableModel planeModel = new DefaultTableModel(new String[]{"ID", "Nereden", "Nereye", "Tarih", "Fiyat", "Tip", "Saat"}, 0);

        tbl_plane.setModel(planeModel);
        tbl_plane.getTableHeader().setReorderingAllowed(false);
        tbl_plane.getColumnModel().getColumn(0).setMinWidth(0);
        tbl_plane.getColumnModel().getColumn(0).setMaxWidth(0);
        tbl_plane.getColumnModel().getColumn(0).setWidth(0);

        loadTravels(planeModel, "Plane");
        addRightClickMenu(tbl_plane, "Plane");

    }

    private void addRightClickMenu(JTable table, String vehicleType) {
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem addToCart = new JMenuItem("Sepete Ekle");
        popupMenu.add(addToCart);

        addToCart.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1 && vehicleType.equals("Bus")) {
                String id = table.getValueAt(row,0).toString();
                String from = table.getValueAt(row, 1).toString();
                String to = table.getValueAt(row, 2).toString();
                String date = table.getValueAt(row, 3).toString();
                double price = Double.parseDouble(table.getValueAt(row, 4).toString());
                String type = table.getValueAt(row, 5).toString();
                String clock = table.getValueAt(row, 6).toString();

                new BusReservation(new Travel(id,vehicleType, from, to, date, price, type, clock), passenger);
            } else if (row != -1) {
                String id = table.getValueAt(row,0).toString();
                String from = table.getValueAt(row, 1).toString();
                String to = table.getValueAt(row, 2).toString();
                String date = table.getValueAt(row, 3).toString();
                double price = Double.parseDouble(table.getValueAt(row, 4).toString());
                String type = table.getValueAt(row, 5).toString();
                String clock = table.getValueAt(row, 6).toString();
                if (type.equals("3+3")) {
                    new PlaneReservation(new Travel(id,vehicleType, from, to, date, price, "", clock),passenger);
                } else {
                    new PlaneReservation2(new Travel(id,vehicleType, from, to, date, price, "", clock), passenger);
                }
            }
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                if (row != -1) {
                    table.setRowSelectionInterval(row, row);
                }
                if (e.isPopupTrigger()) {
                    showPopup(e);
                }
            }

            public void mouseReleased(java.awt.event.MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                if (row != -1) {
                    table.setRowSelectionInterval(row, row);
                }
                if (e.isPopupTrigger()) {
                    showPopup(e);
                }
            }

            private void showPopup(java.awt.event.MouseEvent e) {
                popupMenu.show(e.getComponent(), e.getX(), e.getY());
            }
        });
    }


    private void setupTableInteractionMenu(JTable table) {
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem removeTravel = new JMenuItem("Sefer Sil");
        popupMenu.add(removeTravel);

        removeTravel.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                String id = table.getValueAt(row,0).toString();
                String name = passenger.getUserName();
                String seat = table.getValueAt(row,7).toString();

                //Bu bilgileri log oluşturmak için tek tek almak zorunda kaldım, eğer daha mantıklı bir şekilde yapılabilirse öyle yaparız.
                String from = table.getValueAt(row, 1).toString();
                String to = table.getValueAt(row, 2).toString();
                String date = table.getValueAt(row, 3).toString();
                double price = Double.parseDouble(table.getValueAt(row, 4).toString());
                String type = table.getValueAt(row, 5).toString();
                String clock = table.getValueAt(row, 6).toString();

                Travel travel = new Travel(id, "Bus", from, to, date, price, type, clock);
                List<String> cancelledSeats = List.of(seat);
                List<String> genders = List.of("-");

                cancellationObservable.notifyObservers(cancelledSeats, genders, travel); //Observer tetiklendi.

                String lineToRemove = name+","+id + "," + seat + "," + "-";
                removeLineFromFile("bookings.txt", lineToRemove);
                ((DefaultTableModel) table.getModel()).removeRow(row);
                JOptionPane.showMessageDialog(table, "Sefer silindi:\n" + lineToRemove);
            }
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                handleMouseEvent(e);
            }

            public void mouseReleased(java.awt.event.MouseEvent e) {
                handleMouseEvent(e);
            }

            private void handleMouseEvent(java.awt.event.MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                if (row != -1) {
                    table.setRowSelectionInterval(row, row); // Sol ve sağ tıklamada satırı seç
                }

                if (e.isPopupTrigger()) {
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

    }

    private void removeLineFromFile(String filePath, String lineToRemove) {
        File inputFile = new File(filePath);
        File tempFile = new File("temp_bookings.txt");

        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                String[] partsCurrent = currentLine.split(",");
                String[] partsRemove = lineToRemove.split(",");
                if (partsRemove[0].equalsIgnoreCase(partsCurrent[0]) && partsRemove[1].equalsIgnoreCase(partsCurrent[1])
                        && partsRemove[2].equalsIgnoreCase(partsCurrent[2])) continue;
                writer.write(currentLine);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
        } else {
            System.err.println("Eski dosya silinemedi.");
        }
    }

    private void loadTravels(DefaultTableModel model, String type, String from, String to, String date, String clock) {
        try (BufferedReader reader = new BufferedReader(new FileReader("travels.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8 && parts[1].equalsIgnoreCase(type)) {
                    boolean isMatch = true;
                    if (!from.isEmpty() && !parts[2].toLowerCase().contains(from.toLowerCase())) isMatch = false;
                    if (!to.isEmpty() && !parts[3].toLowerCase().contains(to.toLowerCase())) isMatch = false;
                    if (!date.isEmpty() && !parts[4].contains(date)) isMatch = false;
                    if (!clock.isEmpty() && !parts[5].contains(clock)) isMatch = false;

                    if (isMatch) {
                        String travelType = parts[6];
                        model.addRow(new Object[]{parts[0],parts[2], parts[3], parts[4], parts[5], travelType, parts[7]});
                    }
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Dosya okunamadı: " + e.getMessage());
        }
    }

    private void loadTravels(DefaultTableModel model, String type) {
        loadTravels(model, type, "", "", "", "");
    }
}