package main.prac_7.number_8;

import java.awt.print.Printable;

class Book {
    public static void printBooks(Printable[] printables) {
        for (Printable printable : printables) {
            if (printable instanceof Book) {
                System.out.println(printable);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {

    }
}
