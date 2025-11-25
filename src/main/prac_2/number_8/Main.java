package main.prac_2.number_8;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] start = {"one", "two", "three", "four", "five"};
        for (int i = 0; i < start.length / 2; i++) {
            String temp = start[start.length - i - 1];
            start[start.length - i - 1] = start[i];
            start[i] = temp;
        }

        Arrays.stream(start).forEach(word -> System.out.print(word + " "));
    }
}
