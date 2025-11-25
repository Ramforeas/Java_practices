package main.prac_11.number_3;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

enum DisplayMode {
    SHORT, MIDDLE, FULL
}

class Student {
    private Calendar date;
    private String firstName;
    private String secondName;
    private int age;

    public Student(Calendar date, String firstName, String secondName, int age) {
        this.date = date;
        this.date.setLenient(false);
        this.firstName = firstName;
        this.secondName = secondName;
        this.age = age;
    }

    public Calendar getDate() {
        return date;
    }

    public void setDate(Calendar date) {
        this.date = date;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String toStringDate(DisplayMode mode) {
        SimpleDateFormat sdf;
        switch (mode) {
            case SHORT -> sdf = new SimpleDateFormat("E, dd.MM.yy 'at' h:mm a z", Locale.ENGLISH);
            case MIDDLE -> sdf = new SimpleDateFormat("EEEE, dd.MM.yyyy 'at' H:mm:ss z", Locale.ENGLISH);
            case FULL -> sdf = new SimpleDateFormat("EEEE, MMMM dd 'at' HH:mm:ss z", Locale.ENGLISH);

            default -> sdf = null;
        }

        return sdf.format(this.date.getTime());
    }
}


public class Main {
    public static void main(String[] args) {
        Student student = new Student(new GregorianCalendar(2005, Calendar.DECEMBER, 23, 9, 0, 0),
                "Роман", "Нектов", 19);

        System.out.println(student.toStringDate(DisplayMode.SHORT));
        System.out.println(student.toStringDate(DisplayMode.MIDDLE));
        System.out.println(student.toStringDate(DisplayMode.FULL));
    }
}
