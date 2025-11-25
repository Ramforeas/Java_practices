package main.prac_17;

import main.prac_17.number_1.SinglyLinkedList;
import main.prac_17.number_2.DoublyLinkedList;
import main.prac_17.number_3.CircularSinglyLinkedList;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student student1 = new Student(2, "Информатика", 4.5, "Иванов Иван Иванович");
        Student student2 = new Student(3, "Математика", 5.0, "Петрова Анна Сергеевна");
        Student student3 = new Student(1, "Физика", 3.8, "Сидоров Алексей Петрович");
        Student student4 = new Student(4, "Химия", 2.9, "Козлова Мария Дмитриевна");
        Student student5 = new Student(5, "Экономика", 4.2, "Николаев Денис Олегович");

        DoublyLinkedList group = new DoublyLinkedList();
        group.add(student1);
        group.add(student2);
        group.add(student3);
        group.insert(2, student4);
        group.insert(4, student5);
        group.pop();
        group.remove(1);


        group.printAllStudents();

        System.out.println();
        System.out.println();
        group.printStudent(0);
        System.out.println(group.isEmpty());
        group.clear();
        System.out.println(group.isEmpty());
        group.printAllStudents();
    }
}
