package main.prac_8.number_2;

public class Main {
    public static String printRec(int n) {
        if (n == 1) { return "1"; }
        return printRec(n - 1) + " " + String.valueOf(n);
    }
    public static void main(String[] args) {
        System.out.println(printRec(13));
    }
}
