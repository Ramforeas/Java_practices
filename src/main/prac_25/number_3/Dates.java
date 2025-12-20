package main.prac_25.number_3;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Dates {
    public static void main(String[] args) {
        Pattern regex = Pattern.compile("(0[1-9]|[1-3][0-9])/(0[1-9]|1[0-2])/(19[0-9]{2}|[2-9][0-9]{3})");
        Matcher matcher1 = regex.matcher("29/11/2000");
        Matcher matcher2 = regex.matcher("1/1/1989");
        Matcher matcher3 = regex.matcher("01/01/2003");
        System.out.println(matcher1.matches());
        System.out.println(matcher2.matches());
        System.out.println(matcher3.matches());
    }
}
