package main.prac_bonus_MVC.number_3;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CalcView extends JFrame {
    JTextField display = new JTextField();

    ArrayList<JButton> buttons = new ArrayList<>()
    {{
        add(new JButton("7"));
        add(new JButton("8"));
        add(new JButton("9"));
        add(new JButton("/"));
        add(new JButton("4"));
        add(new JButton("5"));
        add(new JButton("6"));
        add(new JButton("*"));
        add(new JButton("1"));
        add(new JButton("2"));
        add(new JButton("3"));
        add(new JButton("-"));
        add(new JButton("0"));
        add(new JButton("."));
        add(new JButton("="));
        add(new JButton("+"));
    }};

    JPanel panel1 = new JPanel();
    JPanel panel2 = new JPanel();

    public CalcView() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(300, 250);
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.ITALIC, 32));

        panel1.setLayout(new FlowLayout());
        display.setPreferredSize(new Dimension(250, 75));
        panel1.add(display);
        add(panel1, BorderLayout.NORTH);

        panel2.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3,3,3,12);

        int in = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                gbc.gridx = j;
                gbc.gridy = i;
                buttons.get(in).setBackground(Color.WHITE);
                buttons.get(in).setPreferredSize(new Dimension(45,20));
                panel2.add(buttons.get(in), gbc);
                in++;
            }
        }
        add(panel2, BorderLayout.CENTER);
    }
}
