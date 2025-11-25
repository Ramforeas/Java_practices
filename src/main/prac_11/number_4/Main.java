package main.prac_11.number_4;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите дату в формате '<год><месяц><день><часы><минуты>': ");
        SimpleDateFormat sdf = new SimpleDateFormat("<yyyy><MM><dd><HH><mm>");
        Date date = null;
        Calendar calendar = Calendar.getInstance();
        String inputDate = scanner.nextLine();

        try {
            checkDate(inputDate);
            date = sdf.parse(inputDate);
        } catch (ParseException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
        calendar.setTime(date);
        System.out.println(date);
        System.out.println(calendar.getTime());
    }

    public static void checkDate(String date) {
        StringTokenizer tokenizer = new StringTokenizer(date,"<>");
        HashMap<String, Integer> parts = new HashMap<>();
        parts.put("year", Integer.parseInt(tokenizer.nextToken()));
        parts.put("month", Integer.parseInt(tokenizer.nextToken()));
        parts.put("dayOfMonth", Integer.parseInt(tokenizer.nextToken()));
        parts.put("hours", Integer.parseInt(tokenizer.nextToken()));
        parts.put("minutes", Integer.parseInt(tokenizer.nextToken()));

        if (0 >= parts.get("dayOfMonth") || parts.get("dayOfMonth") > 31 ||
                0 >= parts.get("month") || parts.get("month") > 12 ||
                parts.get("year") < 0 ||
                0 > parts.get("hours") || parts.get("hours") > 23 ||
                0 > parts.get("minutes") || parts.get("minutes") > 59)
            throw new RuntimeException("ВВЕДЕНЫ НЕПРАВИЛЬНЫЕ ЧИСЛА!!!");
    }
}
