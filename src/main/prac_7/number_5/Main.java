package main.prac_7.number_5;

interface OperString {
    int countOfSymbols();
    String oddString();
    String reverseString();
}

class StringMod implements OperString {
    private String ourString;

    public StringMod(String str) {
        this.ourString = str;
    }

    @Override
    public int countOfSymbols() {
        return ourString.length();
    }

    @Override
    public String oddString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.ourString.length(); i++) {
            if (i % 2 != 0) stringBuilder.append(this.ourString.charAt(i));
        }
        return stringBuilder.toString();
    }

    @Override
    public String reverseString() {
        StringBuilder stringBuilder = new StringBuilder(this.ourString);
        return stringBuilder.reverse().toString();
    }
}

public class Main {
    public static void main(String[] args) {
        StringMod stringMod = new StringMod("HelloWorld");
        System.out.println(stringMod.countOfSymbols());
        System.out.println(stringMod.oddString());
        System.out.println(stringMod.reverseString());
    }
}
