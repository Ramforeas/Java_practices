package main.prac_14.number_2;

import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String str1 = "abcdefghijklmnopqrstuv18340";
        String str2 = "abcdefghijklmnoasdfasdpqrstuv18340";
        Pattern regex = Pattern.compile(str1);
        Matcher matcher1 = regex.matcher(str1);
        Matcher matcher2 = regex.matcher(str2);
        System.out.println(matcher1.matches());
        System.out.println(matcher2.matches());
    }
}



