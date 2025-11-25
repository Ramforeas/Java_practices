package main.prac_3.number_2;

public class Main {
    public static void main(String[] args) {
        Double val = Double.valueOf(3.567);   // 1
        double Val = Double.parseDouble("55.67");    // 2
        int a = Integer.parseInt(Double.toString(535.959));    // 3
        System.out.println(val);    // 4
        String strVal = Double.toString(Val);   // 5
    }
}
