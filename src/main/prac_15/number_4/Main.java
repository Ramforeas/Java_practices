package main.prac_15.number_4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Calculator extends JFrame implements ActionListener {
    JTextField display = new JTextField();
    static boolean isPrevEq = false;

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

    public Calculator() {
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

        for (var item : buttons) {
            item.addActionListener(this);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton pressedButton = (JButton) e.getSource();
        if (!pressedButton.getText().equals("=")){
            if (isPrevEq) {
                display.setText("");
                isPrevEq = false;
            }
            display.setText(display.getText() + pressedButton.getText());
        }
        else {
            String expression = display.getText();
            Pattern pattern = Pattern.compile("(-?\\d+(\\.\\d+)?[+\\-/* ]?)*");
            Matcher matcher = pattern.matcher(expression);
            if (!matcher.matches()) {
                JOptionPane.showMessageDialog(null,
                        "НЕПРАВИЛЬНЫЙ ВВОД ВЫРАЖЕНИЯ", "WARNING", JOptionPane.ERROR_MESSAGE);
                display.setText("");
            }
            else {
                String poolOfOper = "+-/* ";
                if (expression.startsWith("-")) expression = "0" + expression;
                if (!poolOfOper.contains(expression.substring(expression.length() - 1)))
                    expression = expression + " ";
                else expression = expression.substring(0, expression.length() - 1) + " ";
                int l = 0;
                int r = 0;
                ArrayList<Double> digits = new ArrayList<>();
                ArrayList<Character> operations = new ArrayList<>();

                while (l < expression.length() - 1) {
                    if (poolOfOper.contains(expression.substring(r, r + 1))) {
                        digits.add(Double.parseDouble(expression.substring(l, r)));
                        operations.add(expression.charAt(r));
                        l = r + 1;
                    }
                    r++;
                }

                operations.removeLast();

                for (int i = 0; i < operations.size(); i++) {
                    char op = operations.get(i);
                    if (op == '*' || op == '/') {
                        double a = digits.get(i);
                        double b = digits.get(i + 1);
                        double res = (op == '*') ? a * b : a / b;

                        digits.set(i, res);
                        digits.remove(i + 1);
                        operations.remove(i);
                        i--;
                    }
                }

                double result = digits.get(0);
                for (int i = 0; i < operations.size(); i++) {
                    char op = operations.get(i);
                    double b = digits.get(i + 1);
                    if (op == '+') result += b;
                    else if (op == '-') result -= b;
                }

                if (Double.toString(result).length() > 11)
                    display.setText(String.format("%.11f", result));
                else display.setText(Double.toString(result));
                isPrevEq = true;
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        new Calculator().setVisible(true);
    }
}
