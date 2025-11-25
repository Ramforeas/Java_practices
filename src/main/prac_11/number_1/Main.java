package main.prac_11.number_1;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class Main {
    public static void main(String[] args) {
        Calendar startDate = new GregorianCalendar(2025, Calendar.SEPTEMBER, 1,
                18, 0,0);
        startDate.setLenient(false);
        String fullName = "Нектов Роман";
        System.out.printf("Разработчик: %s\n" +
                "Задание получил: %s\n" +
                "Задание сдал: %s\n", fullName, startDate.getTime(), new Date());
    }
}
