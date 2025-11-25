package main.prac_8.number_16;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static ArrayList<Integer> countOfMax(ArrayList<Integer> values) {
        int val = Integer.parseInt(scanner.nextLine());
        if (val == 0) return values;
        if (values.isEmpty()) {
            values.add(val);
            return countOfMax(values);
        }
        else {
            if (val > values.getLast()) {
                values.clear();
                values.add(val);
            } else if (val == values.getLast()) values.add(val);
        }
        return countOfMax(values);
    }

    public static void main(String[] args) {
        countOfMax(new ArrayList<Integer>()).stream().forEach(System.out::println);
    }
}
