package ui;

import factory.UserFactory;
import model.Admin;
import model.Passenger;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class LoginFrame extends JFrame {
    private JLabel lbl_user_name;
    private JTextField fld_user_name;
    private JLabel lbl_password;
    private JPasswordField fld_password;
    private JLabel lbl_role;
    private JComboBox cmb_box_role;
    private JButton btn_login;

    private JPanel container;
    private JLabel lbl_register_normal;
    private JLabel lbl_register_link;
    private JPanel pnl_top;
    private JPanel pnl_bottom;
    private JLabel lbl_title;

    private List<User> userList = new ArrayList<>();



    public LoginFrame() {
        setContentPane(container);
        setTitle("Rezervasyon Sistemi Girişi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 375);

        setLocationRelativeTo(null);

        try {
            List<String> satirlar = Files.readAllLines(Paths.get("user.txt"));
            for (String satir : satirlar) {
                List<String> userFeatures = List.of(satir.split(","));
                userList.add(UserFactory.createUser(userFeatures.get(0), userFeatures.get(1), userFeatures.get(2)));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        btn_login.addActionListener(e -> login());


        lbl_register_link.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new RegisterFrame();
                dispose();
            }
            public void mouseEntered(MouseEvent e){
                lbl_register_link.setForeground(Color.BLACK);
            }
            public void mouseExited(MouseEvent e){
                lbl_register_link.setForeground(Color.RED);
            }
        });

        setVisible(true);

    }

    private void login() {
        String username = fld_user_name.getText();
        String password = new String(fld_password.getPassword());
        String tempRole = (String) cmb_box_role.getSelectedItem();
        String role;

        if (username.equals("")){
            JOptionPane.showMessageDialog(this, "Kullanıcı adı boş kalamaz!");
            throw new NullPointerException("userName cannot be null!");
        }if (password.equals("")){
            JOptionPane.showMessageDialog(this, "Şifre boş kalamaz!");
            throw new NullPointerException("Password cannot be null!");
        }

        assert tempRole != null;
        if(tempRole.equals("Yolcu")){
            role = "PASSENGER";
            for (User user : userList) {
                if (user.checkUser(username,password) &&
                        user.getRole().equals(role)) {
                    Passenger passenger = (Passenger) user;
                    JOptionPane.showMessageDialog(this, "Sefer listesine yönlendiriliyorsunuz.");
                    new TravelSelectionFrame(passenger);
                    this.dispose();
                    return;
                }
            }

        } else if (tempRole.equals("Yönetici")) {
            role = "ADMIN";
            for (User user : userList) {
                if (user.checkUser(username,password) &&
                        user.getRole().equals(role)) {


                    if (user instanceof Admin) {
                        JOptionPane.showMessageDialog(this, "Admin paneline yönlendiriliyorsunuz.");
                        new AdminPanelFrame();
                    }

                    this.dispose();
                    return;
                }
            }
        }else{
            JOptionPane.showMessageDialog(this, "Rol boş kalamaz!");
            throw new InputMismatchException("Unknown role!");
        }

        JOptionPane.showMessageDialog(this, "Hatalı giriş bilgileri.", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
    }
}
