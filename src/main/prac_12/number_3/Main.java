package main.prac_12.number_3;

import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        final int[] countOfClick = {0};
        ArrayList<String> paths = new ArrayList<>() {{
            add("C:\\Users\\USER\\Desktop\\Практика №5 (Java)\\Разрезанное фото на части  progif.ru\\1.jpg");
            add("C:\\Users\\USER\\Desktop\\Практика №5 (Java)\\Разрезанное фото на части  progif.ru\\2.jpg");
            add("C:\\Users\\USER\\Desktop\\Практика №5 (Java)\\Разрезанное фото на части  progif.ru\\3.jpg");
            add("C:\\Users\\USER\\Desktop\\Практика №5 (Java)\\Разрезанное фото на части  progif.ru\\4.jpg");
            add("C:\\Users\\USER\\Desktop\\Практика №5 (Java)\\Разрезанное фото на части  progif.ru\\5.jpg");
            add("C:\\Users\\USER\\Desktop\\Практика №5 (Java)\\Разрезанное фото на части  progif.ru\\6.jpg");
        }};

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        Timer timer = new Timer(3000, ev -> {
            if (frame.getContentPane().getComponentCount() > 0) frame.getContentPane().remove(0);

            ImageIcon icon = new ImageIcon(paths.get(countOfClick[0]));
            JLabel label = new JLabel(icon);
            countOfClick[0] = (countOfClick[0] + 1) % paths.size();
            frame.add(label);

            frame.revalidate();
        });

        frame.setVisible(true);
        timer.start();
    }
}