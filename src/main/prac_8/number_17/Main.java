package main.prac_8.number_17;

import java.util.Scanner;


public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static int maxElement() {
        int curr = Integer.parseInt(scanner.nextLine());
        if (curr == 0) return 0;
        return Math.max(curr, maxElement());
    }
    public static void main(String[] args) {
        System.out.println(maxElement());
    }
}
