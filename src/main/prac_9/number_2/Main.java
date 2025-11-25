package main.prac_9.number_2;

import java.util.Comparator;
import java.util.Random;

class Student {
    private String firstName;
    private String secondName;
    private int age;
    private int score;

    public Student(String secondName, String firstName, int age, int score) {
        this.firstName = firstName;
        this.secondName = secondName;
        this.age = age;
        this.score = score;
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

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
    public String getFullData() {
        return String.format("==========================\n" +
                "Полное имя: %s\n" +
                "Возраст: %d\n" +
                "Баллы: %d\n", this.secondName + " " + this.firstName, this.age, this.score);
    }
}

class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return o1.getScore() - o2.getScore();
    }
}

class QuickSort {
    private QuickSort() {}
    private static Student[] arr;
    private static Comparator<Student> comp;

    public static void quickSort(Comparator<Student> comp, Student[] arr, int l, int r) {
        QuickSort.arr = arr;
        QuickSort.comp = comp;

        if (l < r) {
            int after_index = partition(l,r);
            quickSort(QuickSort.comp, QuickSort.arr, l, after_index - 1);
            quickSort(QuickSort.comp, QuickSort.arr, after_index + 1, r);
        }
    }

    private static int partition(int l, int r) {
        Random random = new Random();
        int valueIndex = random.nextInt(r - l + 1) + l;

        Student temp1 = arr[r];
        arr[r] = arr[valueIndex];
        arr[valueIndex] = temp1;
        valueIndex = r;

        for (int i = r - 1; i >= l; i--) {
            if (comp.compare(arr[i], arr[valueIndex]) < 0) {
                if (arr[i] != arr[valueIndex]) {
                    Student temp2 = arr[valueIndex - 1];
                    arr[valueIndex - 1] = arr[i];
                    arr[i] = temp2;
                }

                Student temp3 = arr[valueIndex - 1];
                arr[valueIndex - 1] = arr[valueIndex];
                arr[valueIndex] = temp3;

                valueIndex--;
            }
        }
        return valueIndex;
    }
}

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Vladimirov", "Ivan", 20, 135),
                new Student("Petrova", "Maria", 21, 148),
                new Student("Sidorov", "Alexey", 19, 130),
                new Student("Kozlova", "Olga", 22, 155),
                new Student("Nikolaev", "Dmitry", 20, 140),
                new Student("Volkova", "Anna", 23, 130),
                new Student("Orlov", "Sergey", 21, 145),
                new Student("Lebedeva", "Ekaterina", 19, 138)
        };

        QuickSort.quickSort(new SortingStudentsByGPA(), students, 0, students.length - 1);

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].getFullData());
        }
    }
}
