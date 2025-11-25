package main.prac_14.number_8;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

interface Filter {
    boolean apply(Object ob);
}

public class Main {
    public static <T> T[] filter(T[] arr, Filter fil) {
        ArrayList<T> list = new ArrayList<>();

        for (T item : arr) {
            if (fil.apply(item))
                list.add(item);
        }

        T[] resArr = (T[]) Array.newInstance(arr.getClass().getComponentType(), list.size());

        return list.toArray(resArr);
    }

    public static <T> void printArray(T[] arr) {
        System.out.println("========================");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        String[] words = {"яблоко", "машина", "природа", "астрономия", "биология",
                "рисунок", "радость", "путешествие", "фотография", "литература", "эксперимент"};
        Filter longWordsFilter = new Filter() {
            @Override
            public boolean apply(Object ob) {
                return ((String) ob).length() > 7;
            }
        };

        String[] resLongWords = filter(words, longWordsFilter);
        printArray(resLongWords);

        Integer[] values = {4, 64, 3, 56, 0, 0, -3, 43, 55, 12, 10, 35};
        Filter bigValuesFilter = new Filter() {
            @Override
            public boolean apply(Object ob) {
                return ((Integer) ob) > 30;
            }
        };

        Integer[] bigValues = filter(values, bigValuesFilter);
        printArray(bigValues);
    }
}
