package main.prac_22;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RPNCalcController implements ActionListener {
    private RPNCalcView view;
    private RPNCalcModel model;
    private static boolean isPrevEq = false;

    public RPNCalcController(RPNCalcView view, RPNCalcModel model) {
        this.view = view;
        this.model = model;

        for (var item : view.buttons) {
            item.addActionListener(this);
        }
    }

    public void start() {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                view.setVisible(true);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton pressedButton = (JButton) e.getSource();

        if (!pressedButton.getText().equals("=")){
            if (isPrevEq) {
                view.display.setText("");
                isPrevEq = false;
            }
            view.display.setText(view.display.getText() + pressedButton.getText());
        }
        else {
            try {
                double res = model.rpnCalculate(view.display.getText());
                if (Double.toString(res).length() > 11)
                    view.display.setText(String.format("%.11f", res));
                else view.display.setText(Double.toString(res));
                isPrevEq = true;
            }
            catch (Exception ex) {
                JOptionPane.showMessageDialog(null,
                        ex.getMessage(), "WARNING", JOptionPane.ERROR_MESSAGE);
                view.display.setText("");
            }
        }
    }
}

