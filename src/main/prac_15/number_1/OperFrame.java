package main.prac_15.number_1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class OperFrame extends JFrame {
    JTextField val1 = new JTextField(10);
    JTextField val2 = new JTextField(10);
    JLabel lab1 = new JLabel("1st value:");
    JLabel lab2 = new JLabel("2nd value:");
    JButton add = new JButton("Addition");
    JButton sub = new JButton("Subtraction");
    JButton div = new JButton("Division");
    JButton mult = new JButton("Multiplication");

    public OperFrame() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 200);
        setLayout(new FlowLayout());

        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();

        panel1.setSize(300, 50);
        panel2.setSize(300, 50);
        panel3.setSize(300, 100);

        panel1.setLayout(new FlowLayout());
        panel2.setLayout(new FlowLayout());
        panel3.setLayout(new GridLayout(2,2));

        panel1.add(lab1);
        panel1.add(val1);
        panel2.add(lab2);
        panel2.add(val2);
        panel3.add(add);
        panel3.add(sub);
        panel3.add(div);
        panel3.add(mult);

        add(panel1);
        add(panel2);
        add(panel3);

        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Double first = Double.parseDouble(val1.getText());
                    Double second = Double.parseDouble(val2.getText());
                    JOptionPane.showMessageDialog(null, "Result: " + (first+second), " ", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Wrong values!!!", " ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        mult.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Double first = Double.parseDouble(val1.getText());
                    Double second = Double.parseDouble(val2.getText());
                    JOptionPane.showMessageDialog(null, "Result: " + (first*second), " ", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Wrong values!!!", " ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        sub.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Double first = Double.parseDouble(val1.getText());
                    Double second = Double.parseDouble(val2.getText());
                    JOptionPane.showMessageDialog(null, "Result: " + (first-second), " ", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Wrong values!!!", " ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        div.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Double first = Double.parseDouble(val1.getText());
                    Double second = Double.parseDouble(val2.getText());
                    if (second == 0) throw new Exception();
                    JOptionPane.showMessageDialog(null, "Result: " + (first/second), " ", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Wrong values!!!", " ", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

    }

    public static void main(String[] args) {
        new OperFrame().setVisible(true);
    }
}
