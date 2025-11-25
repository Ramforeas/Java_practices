package main.prac_15.number_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Menu extends JFrame {
    String[] items;
    JComboBox<String> menu;

    public Menu() {
        items = new String[] {"Australia", "China", "England", "Russia"};
        menu = new JComboBox<>(items);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        setSize(300, 200);
        add(menu);
        menu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JComboBox<String> source = (JComboBox<String>) e.getSource();
                String name = (String)source.getSelectedItem();
                try {
                    JOptionPane.showMessageDialog(null, printInfo(name), name, JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    public String printInfo(String name) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(
                "C:\\Users\\USER\\IdeaProjects\\Practices\\src\\main\\prac_15\\number_2\\" + name + ".txt"))) {
            while (reader.ready()) {
                content.append(reader.readLine() + "\n");
            }
        }
        return content.toString();
    }

    public static void main(String[] args) {
        new Menu().setVisible(true);
    }
}
