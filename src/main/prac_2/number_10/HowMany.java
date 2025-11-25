package main.prac_2.number_10;

import java.util.Scanner;

public class HowMany {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите ваш текст:");
        int count = 0;
        String text = "";

        while (!(text = scanner.nextLine()).equals("")) {
            String[] temp = text.trim().split(" ");
            for (int i = 0; i < temp.length; i++) {
                if (temp[i].trim().length() > 0) {
                    count++;
                }
            }
        }
        System.out.printf("Было введенно %d слов", count);
    }
}
