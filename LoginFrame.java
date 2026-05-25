package lk8pemlan;

import javax.swing.*;

public class LoginFrame extends JFrame {
    private JTextField tfUsername;
    private JPasswordField tfPassword;

    public LoginFrame() {
        setTitle("Login Perpustakaan");
        setSize(360, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        initUI();
    }

    private void initUI() {
        JLabel lblJudul = new JLabel("LOGIN APLIKASI PERPUSTAKAAN");
        lblJudul.setBounds(70, 20, 250, 25);
        add(lblJudul);

        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(40, 65, 100, 25);
        add(lblUser);

        tfUsername = new JTextField();
        tfUsername.setBounds(140, 65, 160, 25);
        add(tfUsername);

        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(40, 100, 100, 25);
        add(lblPass);

        tfPassword = new JPasswordField();
        tfPassword.setBounds(140, 100, 160, 25);
        add(tfPassword);

        JButton btnLogin = new JButton("Login");
        JButton btnDaftar = new JButton("Daftar");

        btnLogin.setBounds(70, 145, 90, 30);
        btnDaftar.setBounds(180, 145, 90, 30);

        add(btnLogin);
        add(btnDaftar);

        btnLogin.addActionListener(e -> prosesLogin());
        btnDaftar.addActionListener(e -> dialogDaftar());
    }

    private void prosesLogin() {
        String username = tfUsername.getText().trim();
        String password = new String(tfPassword.getPassword());

        Auth auth = new Auth();
        if (auth.authenticate(username, password)) {
            JOptionPane.showMessageDialog(this, "Login berhasil sebagai " + auth.getRole());
            dispose();
            new MainFrame(auth).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void dialogDaftar() {
        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        JComboBox<String> role = new JComboBox<>(new String[]{"default", "admin"});

        Object[] fields = {"Username:", user, "Password:", pass, "Role:", role};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Daftar Akun", JOptionPane.OK_CANCEL_OPTION);

        if (opt == JOptionPane.OK_OPTION) {
            try {
                Auth.daftar(user.getText().trim(), new String(pass.getPassword()), role.getSelectedItem().toString());
                JOptionPane.showMessageDialog(this, "Akun berhasil dibuat.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DataAwal.buatJikaKosong();
            new LoginFrame().setVisible(true);
        });
    }
}
