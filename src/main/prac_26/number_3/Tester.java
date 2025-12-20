package main.prac_26.number_3;

public class Tester {
    public static void main(String[] args) {
        IterSinglyLinkedList<Integer> list1 = new IterSinglyLinkedList<Integer>();
        list1.add(10);
        list1.add(20);
        list1.add(30);

        System.out.println("Список из целых чисел:");
        for (Integer el : list1) {
            System.out.print(el + " ");
        }

        IterSinglyLinkedList<String> list2 = new IterSinglyLinkedList<String>();
        list2.add("Test");
        list2.add("of");
        list2.add("iterator");

        System.out.println("\n\nСписок из строк:");
        for (String el : list2) {
            System.out.print(el + " ");
        }
    }
}
