package main.prac_11.number_5;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        long start, end;
        ArrayList<Integer> arr = new ArrayList<>();
        LinkedList<Integer> lst = new LinkedList<>();

        for (int i = 0; i < 5000000; i++) {
            arr.add(rand.nextInt(5000));
            lst.add(rand.nextInt(5000));
        }

        System.out.println("Операция вствки (2500000 элемент): ");
        start = System.currentTimeMillis();
        arr.add(2500000, 6000);
        end = System.currentTimeMillis();
        System.out.println("Время для массива: " + (end-start));
        start = System.currentTimeMillis();
        lst.add(2500000, 6000);
        end = System.currentTimeMillis();
        System.out.println("Время для листа: " + (end-start));

        System.out.println("======================================");

        System.out.println("Операция добавления в конец: ");
        start = System.currentTimeMillis();
        arr.add(7000);
        end = System.currentTimeMillis();
        System.out.println("Время для массива: " + (end-start));
        start = System.currentTimeMillis();
        lst.add(7000);
        end = System.currentTimeMillis();
        System.out.println("Время для листа: " + (end-start));

        System.out.println("======================================");

        System.out.println("Операция удаления (2500000 элемент): ");
        start = System.currentTimeMillis();
        arr.remove( 2500000);
        end = System.currentTimeMillis();
        System.out.println("Время для массива: " + (end-start));
        start = System.currentTimeMillis();
        lst.remove(2500000);
        end = System.currentTimeMillis();
        System.out.println("Время для листа: " + (end-start));

        System.out.println("======================================");

        System.out.println("Операция посика (число 6000): ");
        start = System.currentTimeMillis();
        arr.indexOf(6000);
        end = System.currentTimeMillis();
        System.out.println("Время для массива: " + (end-start));
        start = System.currentTimeMillis();
        lst.indexOf(6000);
        end = System.currentTimeMillis();
        System.out.println("Время для листа: " + (end-start));
    }
}
