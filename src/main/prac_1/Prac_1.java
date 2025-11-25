package main.prac_1;

import java.util.Scanner;

public class Prac_1 {
    public static int factorial(int value) {
        int res = 1;
        for (int i = 1; i <= value; i++) {
            res *= i;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /*
        System.out.println("Введите кол-во элементов: ");
        int[] arr = new int[Integer.parseInt(scanner.nextLine())];
        System.out.println("Введите список чисел:\n");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(scanner.nextLine());
        }
        System.out.println(Arrays.stream(arr).sum());
        System.out.println(Arrays.stream(arr).sum() / arr.length);
        */

        /*
        System.out.println("Введите кол-во элементов: ");
        int[] arr = new int[Integer.parseInt(scanner.nextLine())];
        System.out.println("Введите список чисел:");
        int index = 0;

        do {
            arr[index] = Integer.parseInt(scanner.nextLine());
            index++;
        } while (index < arr.length);

        index = 0;
        int minEl = Integer.MAX_VALUE;
        int maxEl = Integer.MIN_VALUE;

        while (index < arr.length) {
            if (arr[index] < minEl) {
                minEl = arr[index];
            }
            if (arr[index] > maxEl) {
                maxEl = arr[index];
            }
            index++;
        }
        System.out.print("Исходый массив: 4");
        Arrays.stream(arr).forEach(el -> System.out.print(el + " "));
        System.out.println();
        System.out.println("Минимальный элемент: " + minEl);
        System.out.println("Максимальный элемент: " + maxEl);
        */

        /*
        for (int i = 0; i < args.length; i++) {
            System.out.println(args[i]);
        }
        */

        /*
        for (int i = 1; i <= 10; i++) {
            System.out.println(1 / i);
            System.out.printf("Элемент под номером %d равен %.2f", i, 1 * 1.0 / i);
        }
         */

        //System.out.println(factorial(7));

    }
}
