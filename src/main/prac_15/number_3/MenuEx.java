package main.prac_15.number_3;

import javax.swing.*;
import java.awt.*;

public class MenuEx extends JFrame {
    JMenuBar bar = new JMenuBar();

    JMenu file = new JMenu("File");
    JMenu edit = new JMenu("Edit");
    JMenu help = new JMenu("Help");

    JMenuItem save = new JMenuItem("Save");
    JMenuItem exit = new JMenuItem("Exit");

    JMenuItem copy = new JMenuItem("Copy");
    JMenuItem cut = new JMenuItem("Cut");
    JMenuItem paste = new JMenuItem("Paste");

    JPanel panel1 = new JPanel();
    JPanel panel2 = new JPanel();

    JButton button1 = new JButton("Button 1");
    JButton button2 = new JButton("Button 2");

    JTextArea area = new JTextArea();

    public MenuEx() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 200);
        setLayout(new BorderLayout());

        file.add(save);
        file.add(exit);

        edit.add(copy);
        edit.add(cut);
        edit.add(paste);

        bar.add(file);
        bar.add(edit);
        bar.add(help);

        setJMenuBar(bar);

        panel1.setSize(300,50);
        panel1.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel1.add(button1);
        panel1.add(button2);
        add(panel1, BorderLayout.NORTH);

        area.setPreferredSize(new Dimension(50, 50));
        panel2.setLayout(new GridLayout(1,1));
        panel2.add(area);
        add(panel2, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new MenuEx().setVisible(true);
    }
}
