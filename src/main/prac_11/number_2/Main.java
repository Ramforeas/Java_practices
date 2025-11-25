package main.prac_11.number_2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Date curDate = new Date();
        Date inputDate = null;
        System.out.println("Введите дату в формате 'день.месяц.год часы:минтуы:секунды': ");
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        String date = scanner.nextLine();

        try {
            checkDate(date);
            inputDate = sdf.parse(date);
        } catch (ParseException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }

        if (curDate.before(inputDate))
            System.out.println("Введеная дата идет ПОСЛЕ текущей");
        else if (curDate.after(inputDate))
            System.out.println("Введеная дата идет ДО текущей");
        else
            System.out.println("Даты равны");
        System.out.println(inputDate);
    }

    public static void checkDate(String date) {
        StringTokenizer tokenizer = new StringTokenizer(date,". :");
        HashMap<String, Integer> parts = new HashMap<>();
        parts.put("dayOfMonth", Integer.parseInt(tokenizer.nextToken()));
        parts.put("month", Integer.parseInt(tokenizer.nextToken()));
        parts.put("year", Integer.parseInt(tokenizer.nextToken()));
        parts.put("hours", Integer.parseInt(tokenizer.nextToken()));
        parts.put("minutes", Integer.parseInt(tokenizer.nextToken()));
        parts.put("seconds", Integer.parseInt(tokenizer.nextToken()));

        if (0 >= parts.get("dayOfMonth") || parts.get("dayOfMonth") > 31 ||
                0 >= parts.get("month") || parts.get("month") > 12 ||
                parts.get("year") < 0 ||
                0 > parts.get("hours") || parts.get("hours") > 23 ||
                0 > parts.get("minutes") || parts.get("minutes") > 59 ||
                0 > parts.get("seconds") || parts.get("seconds") > 59) throw new RuntimeException("ВВЕДЕНЫ НЕПРАВИЛЬНЫЕ ЧИСЛА!!!");
    }
}
