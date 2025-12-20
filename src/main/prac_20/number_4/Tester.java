package main.prac_20.number_4;

import java.util.Arrays;

public class Tester {
    public static void main(String[] args) {

        // MinMax
        Integer[] numbers = {3, 7, 1, 9, 2};
        MinMax<Integer> mm = new MinMax<>(numbers);

        System.out.print("Массив чисел: ");
        Arrays.stream(numbers).forEach(el -> System.out.print(el + " "));
        System.out.println("\nMin: " + mm.min());
        System.out.println("Max: " + mm.max());
        System.out.println("===========================");

        //Calculator
        System.out.println("5 + 2.5 = " + Calculator.sum(5, 2.5));
        System.out.println("10 - 3 = " + Calculator.subtract(10, 3));
        System.out.println("4 * 1.5 = " + Calculator.multiply(4, 1.5));
        System.out.println("7 / 2 = " + Calculator.divide(7, 2));
    }
}
