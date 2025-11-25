package main.prac_3.number_1_3;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] arr = new int[4];
        Random rand = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(10, 100);
        }
        Arrays.stream(arr).forEach(el -> System.out.print(el + " "));
        System.out.println();

        boolean flag = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) flag = false;
        }

        if (flag) System.out.println("Последовательность возрастаюшая!");
        flag = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) flag = false;
        }

        if (flag) System.out.println("Последовательность убывающая!");
    }
}
