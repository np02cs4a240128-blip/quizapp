package quizapp.ui;

import quizapp.manager.Manager;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {

    public LoginPanel(Manager manager, AppFrame frame) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField username = new JTextField(20);
        JPasswordField password = new JPasswordField(20);

        JButton login = new JButton("Login");
        JButton register = new JButton("Register");

        gbc.gridx=0; gbc.gridy=0; add(new JLabel("Username:"), gbc);
        gbc.gridx=1; add(username, gbc);

        gbc.gridx=0; gbc.gridy=1; add(new JLabel("Password:"), gbc);
        gbc.gridx=1; add(password, gbc);

        gbc.gridx=0; gbc.gridy=2; add(login, gbc);
        gbc.gridx=1; add(register, gbc);

        login.addActionListener(e -> {
            try {
                boolean ok = manager.login(username.getText().trim(), new String(password.getPassword()));
                if (ok) frame.showDashboard();
                else JOptionPane.showMessageDialog(this, "Invalid login.", "Login", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        register.addActionListener(e -> frame.showScreen(AppFrame.REGISTER));
    }
}