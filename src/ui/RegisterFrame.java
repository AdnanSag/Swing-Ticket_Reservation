package ui;

import javax.swing.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.InputMismatchException;
import java.util.List;

public class RegisterFrame extends JFrame{
    private JPanel container;
    private JTextField fld_user_name;
    private JComboBox cmb_box_role;
    private JButton btn_register;
    private JButton btn_back;
    private JLabel lbl_user_name;
    private JLabel lbl_role;
    private JCheckBox check_box;
    private JCheckBox check_box_ctrl;
    private JPasswordField fld_password;
    private JPasswordField fld_password_ctrl;
    private JLabel lbl_title;
    private JPanel pnl_bottom;
    private JPanel pnl_top;
    private JLabel lbl_password;
    private JLabel lbl_password_ctrl;

    public RegisterFrame() {
        setContentPane(container);
        setTitle("Üye ol");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null);
        btn_register.addActionListener(e -> {
            register();
        });
        btn_back.addActionListener(e -> {
            new LoginFrame();
            this.dispose();
        });
        char defaultEcho = fld_password.getEchoChar();
        check_box.addActionListener(e -> {
            if (check_box.isSelected()) {
                fld_password.setEchoChar((char) 0);
            } else {
                fld_password.setEchoChar(defaultEcho);
            }
        });

        check_box_ctrl.addActionListener(e -> {
            if (check_box_ctrl.isSelected()) {
                fld_password_ctrl.setEchoChar((char) 0);
            } else {
                fld_password_ctrl.setEchoChar(defaultEcho);
            }
        });



        setVisible(true);
    }

    private void register() {
        String username = fld_user_name.getText();
        String password = new String(fld_password.getPassword());
        String passwordCtrl = new String(fld_password_ctrl.getPassword());
        String tempRole = (String) cmb_box_role.getSelectedItem();
        String role;

        if (username.equals("")){
            JOptionPane.showMessageDialog(this, "Kullanıcı adı boş kalamaz!");
            throw new NullPointerException("userName cannot be null!");
        }if (password.equals("")){
            JOptionPane.showMessageDialog(this, "Şifre boş kalamaz!");
            throw new NullPointerException("Password cannot be null!");
        }if (!password.equals(passwordCtrl)){
            JOptionPane.showMessageDialog(this, "Hatalı şifre girilmiştir!");
            throw new InputMismatchException("Password cannot be different!");
        }
//        if (password.length() < 8){
//            JOptionPane.showMessageDialog(this, "Şifre en az 8 karakter olmalıdır!");
//            throw new InputMismatchException("Password cannot be short!");
//        }
        assert tempRole != null;
        if(tempRole.equals("Yolcu")){
            role = "PASSENGER";
        } else if (tempRole.equals("Yönetici")) {
            role = "ADMIN";
        }else{
            JOptionPane.showMessageDialog(this, "Rol boş kalamaz!");
            throw new InputMismatchException("Unknown role!");
        }


        try {
            List<String> lines = Files.readAllLines(Paths.get("user.txt"));
            for (String line : lines) {
                List<String> parts = List.of(line.split(","));
                if (parts.get(1).equals(username) && parts.get(0).equals(role)){
                    JOptionPane.showMessageDialog(this,"Kullanıcı adı kayıtlı!");
                    return;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("user.txt", true))) {
            writer.write(role+","+username+","+password+"\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        JOptionPane.showMessageDialog(this, "Üye kaydı başarılı!");
        this.dispose();
        new LoginFrame();


    }
}
