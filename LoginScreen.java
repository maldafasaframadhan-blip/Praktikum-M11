import java.awt.*;
import javax.swing.*;

public class LoginScreen {

    public static void main(String[] args) {

        // Membuat JFrame
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat Panel dengan GridLayout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // Komponen
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        JLabel kosong = new JLabel("");

        JButton btnLogin = new JButton("Login");

        // Menambahkan komponen ke panel
        panel.add(lblUsername);
        panel.add(txtUsername);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(kosong);
        panel.add(btnLogin);

        // Lambda ActionListener
        btnLogin.addActionListener(e -> {

            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // IF akan mengecek apakah username = admin DAN password = 12345.
            // Jika benar maka login berhasil, jika salah maka login gagal.
            if (username.equals("admin") && password.equals("12345")) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Login Berhasil! Selamat Datang!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Login Gagal! Periksa kembali data Anda!"
                );

            }

        });

        frame.add(panel);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

    }
}