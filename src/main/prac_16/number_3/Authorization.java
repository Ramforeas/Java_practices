package main.prac_16.number_3;

import javax.swing.*;
import java.awt.*;

public class Authorization extends JFrame {
    JPanel panel = new JPanel();
    JLabel service = new JLabel("Service:", SwingConstants.RIGHT);
    JLabel userName = new JLabel("User Name:", SwingConstants.RIGHT);
    JLabel password = new JLabel("Password:", SwingConstants.RIGHT);
    JTextField serField = new JTextField();
    JTextField nameField = new JTextField();
    JTextField passField = new JTextField();

    public Authorization() {
        super("Password application");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 200);
        getContentPane().setBackground(Color.LIGHT_GRAY);
        setLayout(null);

        panel.setSize(400, 100);
        panel.setBackground(Color.LIGHT_GRAY);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(service, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        serField.setPreferredSize(new Dimension(250, 18));
        panel.add(serField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(userName, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        nameField.setPreferredSize(new Dimension(250, 18));
        panel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(password, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        passField.setPreferredSize(new Dimension(250, 18));
        panel.add(passField, gbc);

        add(panel);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Authorization().setVisible(true);
            }
        });
    }
}
