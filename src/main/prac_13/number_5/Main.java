package main.prac_13.number_5;

public class Main {
    public static String numberSplit(String str) {
        String[] parts = new String[4];
        int beginIndex;

        if (str.startsWith("+")) {
            beginIndex = str.length() - 10;
            parts[0] = str.substring(1, beginIndex);
        }

        else if (str.startsWith("8")) {
            beginIndex = 1;
            parts[0] = str.substring(0, beginIndex);
        }
        else
            return "Введен неверный формат номера!";

        parts[1] = str.substring(beginIndex,beginIndex + 3);
        parts[2] = str.substring(beginIndex + 3,beginIndex + 6);
        parts[3] = str.substring(beginIndex + 6,beginIndex + 10);

        return String.format("+<%s><%s>-<%s>-<%s>", parts[0], parts[1], parts[2], parts[3]);
    }
    public static void main(String[] args) {
        System.out.println(numberSplit("+79175655655"));
        System.out.println(numberSplit("89175655655"));
        System.out.println(numberSplit("+104289652211"));
        System.out.println(numberSplit("+4915123456789"));
        System.out.println(numberSplit("+79175655655"));
        System.out.println(numberSplit("+79175655655"));
    }
}
