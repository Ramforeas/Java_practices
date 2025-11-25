package main.prac_17;

import java.util.Scanner;

public class Student {
    private String fullName;
    private double score;
    private String speciality;
    private int course;

    public Student(int course, String speciality, double score, String fullName) {
        this.course = course;
        this.speciality = speciality;
        this.score = score;
        this.fullName = fullName;
    }

    public Student() {
        this.fullName = "";
        this.course = 0;
        this.speciality = "";
        this.score = 0.0;
    }

    public void setData(Scanner scanner) {
        System.out.print("Введите полное имя студента: ");
        this.fullName = scanner.nextLine();

        System.out.print("Введите балл студента: ");
        this.score = Double.parseDouble(scanner.nextLine());

        System.out.print("Введите специальность студента: ");
        this.speciality = scanner.nextLine();

        System.out.print("Введите курс студента: ");
        this.course = Integer.parseInt(scanner.nextLine());
    }

    public void printData() {
        System.out.println("================================");
        System.out.println("Полное имя: " + this.fullName);
        System.out.println("Балл: " + this.score);
        System.out.println("Специальность: " + this.speciality);
        System.out.println("Курс: " + this.course);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }
}
