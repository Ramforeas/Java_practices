package main.prac_18.number_7;

import java.util.Scanner;

class ThrowsDemo {
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        boolean isEx = true;

        while (isEx) {
            try {
                String key = myScanner.next();
                printDetails(key);
                isEx = false;
            } catch (Exception ex) {
                System.out.print("Выброшено исключение. Попробуйте ввести данные еще раз:\t");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            throw e;
        }
    }

    private String getDetails(String key) throws Exception {
        if (key == "") {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }
}

public class Main {
    public static void main(String[] args) {

    }
}
