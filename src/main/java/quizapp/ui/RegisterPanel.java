package quizapp.ui;

import quizapp.manager.Manager;

import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel {

    public RegisterPanel(Manager manager, AppFrame frame) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField username = new JTextField(20);
        JPasswordField password = new JPasswordField(20);

        JButton create = new JButton("Create Account");
        JButton back = new JButton("Back");

        gbc.gridx=0; gbc.gridy=0; add(new JLabel("Username:"), gbc);
        gbc.gridx=1; add(username, gbc);

        gbc.gridx=0; gbc.gridy=1; add(new JLabel("Password:"), gbc);
        gbc.gridx=1; add(password, gbc);

        gbc.gridx=0; gbc.gridy=2; add(create, gbc);
        gbc.gridx=1; add(back, gbc);

        create.addActionListener(e -> {
            try {
                manager.register(username.getText().trim(), new String(password.getPassword()));
                JOptionPane.showMessageDialog(this, "Account created. Please login.");
                frame.showScreen(AppFrame.LOGIN);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        back.addActionListener(e -> frame.showScreen(AppFrame.LOGIN));
    }
}