package main.prac_25.number_5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Password {
    public static void main(String[] args) {
        Pattern regex = Pattern.compile("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])[A-Za-z0-9_]{8,}");
        Matcher matcher1 = regex.matcher("F032_Password");
        Matcher matcher2 = regex.matcher("TrySpy1.");
        Matcher matcher3 = regex.matcher("smart_pass");
        Matcher matcher4 = regex.matcher("A007");
        System.out.println(matcher1.matches());
        System.out.println(matcher2.matches());
        System.out.println(matcher3.matches());
        System.out.println(matcher4.matches());
    }
}
