package main.prac_16.number_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangedArea extends JFrame implements ActionListener {
    JTextArea area = new JTextArea();
    JMenuBar bar = new JMenuBar();
    JMenu colors = new JMenu("Color");
    JMenu fonts = new JMenu("Fonts");

    JMenuItem blue = new JMenuItem("Blue");
    JMenuItem red = new JMenuItem("Red");
    JMenuItem black = new JMenuItem("Black");
    JMenuItem roman = new JMenuItem("Times New Roman");
    JMenuItem serif = new JMenuItem("MS Sans Serif");
    JMenuItem courier = new JMenuItem("Courier New");

    public ChangedArea() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(300, 250);

        Font defaultFont = new Font("Times New Roman", Font.TRUETYPE_FONT, 20);

        JPanel panel = new JPanel();
        area.setFont(defaultFont);
        area.setPreferredSize(new Dimension(230, 175));
        panel.add(area);
        add(panel, BorderLayout.CENTER);

        colors.add(blue);
        colors.add(red);
        colors.add(black);
        fonts.add(roman);
        fonts.add(serif);
        fonts.add(courier);
        bar.add(colors);
        bar.add(fonts);
        setJMenuBar(bar);

        for (int i = 0; i < 2; i++) {
            JMenu menu1 = bar.getMenu(i);
            for (Component item : menu1.getMenuComponents()) {
                ((JMenuItem) item).addActionListener(this);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JMenuItem item = (JMenuItem) e.getSource();
        if (colors.isMenuComponent(item)) {
            switch (item.getText()) {
                case "Blue":
                    area.setForeground(Color.BLUE);
                    break;
                case "Red":
                    area.setForeground(Color.RED);
                    break;
                case "Black":
                    area.setForeground(Color.BLACK);
                    break;
            }
        }
        else if (fonts.isMenuComponent(item))
            area.setFont(new Font(item.getText(), Font.TRUETYPE_FONT, 20));
        area.repaint();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ChangedArea().setVisible(true);
            }
        });
    }
}


