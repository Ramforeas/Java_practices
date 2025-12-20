package main.prac_21.number_5;

import java.util.*;

public class Solution<T, K, V> {
    private T t_data;
    private K k_data;
    private V v_data;

    public Solution(T t_data, K k_data, V v_data) {
        this.t_data = t_data;
        this.k_data = k_data;
        this.v_data = v_data;
    }

    public static <T> ArrayList<T> newArrayList(T... elements) {
        ArrayList<T> list = new ArrayList<>();
        for (T element : elements) {
            list.add(element);
        }
        return list;
    }

    public static <T> HashSet<T> newHashSet(T... elements) {
        HashSet<T> set = new HashSet<>();
        for (T element : elements) {
            set.add(element);
        }
        return set;
    }

    public static <K, V> HashMap<K, V> newHashMap(K[] keys, V[] values) {
        if (keys.length != values.length) {
            throw new IllegalArgumentException("Количество ключей и значений должно совпадать");
        }

        HashMap<K, V> map = new HashMap<>();
        for (int i = 0; i < keys.length; i++) {
            map.put(keys[i], values[i]);
        }
        return map;
    }

    public void printTData() {
        System.out.println("Тип данных T: " + t_data.getClass().getSimpleName());
    }

    public void printKData() {
        System.out.println("Тип данных K: " + k_data.getClass().getSimpleName());
    }

    public void printVData() {
        System.out.println("Тип данных V: " + v_data.getClass().getSimpleName());
    }

    public static void main(String[] args) {
        ArrayList<String> stringList = newArrayList("Hello", "World", "Java");
        System.out.println("ArrayList: " + stringList);

        ArrayList<Integer> intList = newArrayList(1, 2, 3, 4, 5);
        System.out.println("ArrayList чисел: " + intList);

        HashSet<String> stringSet = newHashSet("Apple", "Banana", "Apple", "Orange");
        System.out.println("HashSet: " + stringSet);

        String[] keys = {"key1", "key2", "key3"};
        Integer[] values = {1, 2, 3};
        HashMap<String, Integer> map = newHashMap(keys, values);
        System.out.println("HashMap: " + map);

        Solution<String, Float, Integer> solution = new Solution<String, Float, Integer>("Hello", 33.3f, 123);
        solution.printVData();
        solution.printTData();
    }
}
