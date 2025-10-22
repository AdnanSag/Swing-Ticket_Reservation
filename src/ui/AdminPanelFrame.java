package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import observer.TravelLogger;
import observer.TravelObservable;

public class AdminPanelFrame extends JFrame {

    private JPanel container, pnl_bus, pnl_plane, pnl_filter_bus, pnl_filter_plane, pnl_add_travel, pnl_bottom, pnl_top;
    private JLabel lbl_welcome, lbl_from_bus, lbl_to_bus, lbl_date_bus, lbl_from_plane, lbl_to_plane, lbl_date_plane;
    private JLabel lbl_to, lbl_from, lbl_date, lbl_vehicle_type, lbl_price, lbl_clock_bus, lbl_clock_plane, lbl_type, lbl_clock;
    private JLabel lbl_id_bus, lbl_id_plane, lbl_travel_info;
    private JTable tbl_bus, tbl_plane;
    private JScrollPane scrl_bus, scrl_plane;
    private JTextField fld_from_bus, fld_to_bus, fld_date_bus, fld_from_plane, fld_to_plane, fld_date_plane;
    private JTextField fld_from, fld_to, fld_date, fld_price, fld_clock_bus, fld_clock_plane, fld_clock;
    private JTextField fld_id_bus, fld_id_plane;
    private JButton btn_logout, btn_search_bus, btn_clear_bus, btn_search_plane, btn_clear_plane, btn_add;
    private JComboBox cmb_box_vehicle_type, cmb_box_type;
    private JTabbedPane tabbed_pane;

    private final TravelObservable travelObservable = new TravelObservable();

    public AdminPanelFrame() {
        setContentPane(container);
        setTitle("Admin Paneli");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        travelObservable.addObserver(new TravelLogger());//Observer Eklendi.

        prepareBusTable();
        preparePlaneTable();

        btn_logout.addActionListener(e -> {
            this.dispose();
            new LoginFrame();
        });

        btn_search_bus.addActionListener(e -> {
            String id = fld_id_bus.getText().trim();
            String origin = fld_from_bus.getText().trim();
            String destination = fld_to_bus.getText().trim();
            String date = fld_date_bus.getText().trim();
            String clock = fld_clock_bus.getText().trim();

            DefaultTableModel model = (DefaultTableModel) tbl_bus.getModel();
            model.setRowCount(0);
            loadTravels(model, id,"Bus", origin, destination, date, clock);
        });

        btn_search_plane.addActionListener(e -> {
            String id = fld_id_plane.getText().trim();
            String origin = fld_from_plane.getText().trim();
            String destination = fld_to_plane.getText().trim();
            String date = fld_date_plane.getText().trim();
            String clock = fld_clock_plane.getText().trim();

            DefaultTableModel model = (DefaultTableModel) tbl_plane.getModel();
            model.setRowCount(0);
            loadTravels(model, id,"Plane", origin, destination, date, clock);
        });

        btn_clear_bus.addActionListener(e -> {
            fld_id_bus.setText("");
            fld_to_bus.setText("");
            fld_from_bus.setText("");
            fld_date_bus.setText("");

            DefaultTableModel model = (DefaultTableModel) tbl_bus.getModel();
            model.setRowCount(0);
            loadTravels(model, "Bus");
        });

        btn_clear_plane.addActionListener(e -> {
            fld_id_plane.setText("");
            fld_to_plane.setText("");
            fld_from_plane.setText("");
            fld_date_plane.setText("");

            DefaultTableModel model = (DefaultTableModel) tbl_plane.getModel();
            model.setRowCount(0);
            loadTravels(model, "Plane");
        });

        btn_add.addActionListener(e -> {
            String origin = fld_from.getText().trim();
            String destination = fld_to.getText().trim();
            String date = fld_date.getText().trim();
            String price = fld_price.getText().trim();
            String vehicle = (String) cmb_box_vehicle_type.getSelectedItem();
            String type = (String) cmb_box_type.getSelectedItem();
            String clock = fld_clock.getText().trim();


            if ((type.equals("2+1") || type.equals("2+2")) && vehicle.equals("Otobüs")) {
                addTravel(origin, destination, date, vehicle, price, type, clock);
                DefaultTableModel model = (DefaultTableModel) tbl_bus.getModel();
                model.setRowCount(0);
                loadTravels(model, "Bus");
            } else if ((type.equals("2+2+2") || type.equals("3+3")) && vehicle.equals("Uçak")){
                addTravel(origin, destination, date, vehicle, price, type, clock);
                DefaultTableModel model = (DefaultTableModel) tbl_plane.getModel();
                model.setRowCount(0);
                loadTravels(model, "Plane");
            }else{
                JOptionPane.showMessageDialog(this,"Araç-Tip uyuşmuyor!");
                return;
            }

            cmb_box_vehicle_type.setSelectedItem("");
            fld_to.setText("");
            fld_from.setText("");
            fld_price.setText("");
            fld_date.setText("");
            cmb_box_type.setSelectedItem("");
            fld_clock.setText("");
        });

        setVisible(true);
    }

    private void addTravel(String origin, String destination, String date, String vehicle, String price, String type, String clock) {
        boolean isWritable = origin != null && !origin.isEmpty() &&
                destination != null && !destination.isEmpty() &&
                date != null && !date.isEmpty() &&
                vehicle != null && !vehicle.isEmpty() &&
                price != null && !price.isEmpty() &&
                type != null && !type.isEmpty() &&
                clock != null && !clock.isEmpty();

        String id;
        String lastLine = null;

        try (BufferedReader reader = new BufferedReader(new FileReader("travels.txt"))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                lastLine = currentLine;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (lastLine != null && lastLine.startsWith("TR")) {
            String[] parts = lastLine.split(",", 2);
            String lastID = parts[0];
            int idNumber = Integer.parseInt(lastID.substring(2));
            idNumber++;
            id = String.format("TR%03d", idNumber);
        } else {
            id = "TR001";
        }


        if (isWritable) {
            try {
                FileWriter writer = new FileWriter("travels.txt", true);
                BufferedWriter bufferedWriter = new BufferedWriter(writer);

                if (vehicle.equals("Otobüs")) vehicle = "Bus";
                if (vehicle.equals("Uçak")) vehicle = "Plane";

                String line = id + "," + vehicle + "," + origin + "," + destination + "," + date + "," + price + "," + type + "," + clock;
                bufferedWriter.write(line);
                bufferedWriter.newLine();
                bufferedWriter.close();

                travelObservable.notifyTravelAdded(id); // Observer tetiklendi.

                JOptionPane.showMessageDialog(this, "Sefer Eklendi");

            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Dosya açılamadı");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sefer bilgisinde eksik var!");
        }
    }

    private void prepareBusTable() {
        String[] columnName = new String[]{"ID","Nereden", "Nereye", "Tarih", "Fiyat", "Tip", "Saat"};
        DefaultTableModel busModel = new DefaultTableModel(columnName, 0);
        tbl_bus.setModel(busModel);
        loadTravels(busModel, "Bus");
        setupTableInteractionMenu(tbl_bus, "Bus");
        tbl_bus.getTableHeader().setReorderingAllowed(false);
    }

    private void preparePlaneTable() {
        String[] columnName = new String[]{"ID", "Nereden", "Nereye", "Tarih", "Fiyat", "Tip", "Saat"};
        DefaultTableModel planeModel = new DefaultTableModel(columnName, 0);
        tbl_plane.setModel(planeModel);
        loadTravels(planeModel, "Plane");
        setupTableInteractionMenu(tbl_plane, "Plane");
        tbl_plane.getTableHeader().setReorderingAllowed(false);
    }

    private void loadTravels(DefaultTableModel model,String id, String type, String from, String to, String date, String clock) {
        try (BufferedReader reader = new BufferedReader(new FileReader("travels.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8 && parts[1].equalsIgnoreCase(type)) {
                    boolean isMatch = true;

                    if (!id.isEmpty() && !parts[0].toLowerCase().contains(id.toLowerCase())) isMatch = false;
                    if (!from.isEmpty() && !parts[2].toLowerCase().contains(from.toLowerCase())) isMatch = false;
                    if (!to.isEmpty() && !parts[3].toLowerCase().contains(to.toLowerCase())) isMatch = false;
                    if (!date.isEmpty() && !parts[4].contains(date)) isMatch = false;
                    if (!clock.isEmpty() && !parts[5].contains(clock)) isMatch = false;

                    if (isMatch) {
                        model.addRow(new Object[]{parts[0], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7]});
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dosya okunamadı: " + e.getMessage());
        }
    }

    private void loadTravels(DefaultTableModel model, String type) {
        loadTravels(model,"", type, "", "", "", "");
    }

    //addRightClickMenu metodu islevi ve adı degistirildi!
    private void setupTableInteractionMenu(JTable table, String vehicleType) {
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem removeTravel = new JMenuItem("Sefer Sil");
        popupMenu.add(removeTravel);

        removeTravel.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                String id = table.getValueAt(row,0).toString();
                String from = table.getValueAt(row, 1).toString();
                String to = table.getValueAt(row, 2).toString();
                String date = table.getValueAt(row, 3).toString();
                String price = table.getValueAt(row, 4).toString();
                String type = table.getValueAt(row, 5).toString();
                String clock = table.getValueAt(row, 6).toString();

                String lineToRemove = id+","+vehicleType + "," + from + "," + to + "," + date + "," + price + "," + type + "," + clock;
                removeLineFromFile("travels.txt", lineToRemove);
                ((DefaultTableModel) table.getModel()).removeRow(row);

                travelObservable.notifyTravelDeleted(id); //Observer tetiklendi.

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
        File tempFile = new File("temp_travels.txt");

        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.trim().equals(lineToRemove.trim())) continue;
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
}
