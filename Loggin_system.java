package loggin_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Loggin_system extends JFrame implements ActionListener {

    // Components
    JLabel lblUser, lblPass;
    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin, btnReset;

    /**
     *
     */
    public Loggin_system() {

        // Frame settings
        setTitle("Login System");
        setSize(400, 220);
        setLayout(null);

        // Username Label
        lblUser = new JLabel("User Name");
        lblUser.setBounds(40, 30, 100, 25);
        add(lblUser);

        // Username Field
        txtUser = new JTextField();
        txtUser.setBounds(150, 30, 180, 25);
        add(txtUser);

        // Password Label
        lblPass = new JLabel("Password");
        lblPass.setBounds(40, 70, 100, 25);
        add(lblPass);

        // Password Field
        txtPass = new JPasswordField();
        txtPass.setBounds(150, 70, 180, 25);
        add(txtPass);

        // Login Button (Green)
        btnLogin = new JButton("Login");
        btnLogin.setBounds(60, 120, 100, 30);
        btnLogin.setBackground(Color.GREEN);
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(this);
        add(btnLogin);

        // Reset Button (Cyan)
        btnReset = new JButton("Reset");
        btnReset.setBounds(200, 120, 100, 30);
        btnReset.setBackground(Color.CYAN);
        btnReset.setFocusPainted(false);
        btnReset.addActionListener(this);
        add(btnReset);

        // Close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center on screen
        setVisible(true);
    }

    // Button Actions
    @Override
    public void actionPerformed(ActionEvent e) {

        // LOGIN BUTTON
        if (e.getSource() == btnLogin) {

            String username = txtUser.getText();
            String password = new String(txtPass.getPassword());

            if (username.equals("WAINAINA") && password.equals("password123")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(this, "Oops username or password is incorrect. TRY AGAIN!!");
            }
        }

        // RESET BUTTON
        if (e.getSource() == btnReset) {
            txtUser.setText("");
            txtPass.setText("");
        }
    }

    public static void main(String[] args) {
        Loggin_system loggin_system = new Loggin_system();
    }
}