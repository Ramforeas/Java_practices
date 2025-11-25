package main.prac_17.number_1;

import main.prac_17.Student;

public class SinglyLinkedList {
    private Node head;
    private int size;

    public SinglyLinkedList() {
        this.size = 0;
        this.head = null;
    }

    private class Node {
        private Student studentData;
        private Node nextNode;

        public Node(Student student) {
            this.studentData = student;
            this.nextNode = null;
        }
    }

    public void add(Student student) {
        if (size == 0) {
            head = new Node(student);
        }
        else {
            Node curNode = head;
            while (curNode.nextNode != null) curNode = curNode.nextNode;
            curNode.nextNode = new Node(student);
        }
        size++;
    }

    public void insert(int index, Student student) {
        if (index > size || index < 0) throw new RuntimeException("Неправильный индекс!");
        else if (index == size) this.add(student);
        else {
            Node curNode = head;
            if (index == 0) {
                head = new Node(student);
                head.nextNode = curNode;
                size++;
                return;
            }

            for (int i = 0; i < index - 1; i++)
                curNode = curNode.nextNode;

            Node newNode = new Node(student);
            newNode.nextNode = curNode.nextNode;
            curNode.nextNode = newNode;
            size++;
        }
    }

    public void pop() {
        if (size > 1) {
            Node curNode = head;
            while (curNode.nextNode.nextNode != null) curNode = curNode.nextNode;
            curNode.nextNode = null;
            size--;
        }
        else if (size == 1) {
            head = null;
            size--;
        }
    }

    public void remove(int index) {
        if (index > size || index < 0) throw new RuntimeException("Неправильный индекс!");
        else if (index == size) this.pop();
        else {
            Node curNode = head;
            if (index == 0) {
                head = curNode.nextNode;
                size--;
                return;
            }

            for (int i = 0; i < index - 1; i++)
                curNode = curNode.nextNode;

            curNode.nextNode = curNode.nextNode.nextNode;
            size--;
        }
    }

    public void printStudent(int index) {
        if (index > size || index < 0) throw new RuntimeException("Неправильный индекс!");

        Node curNode = head;
        for (int i = 0; i < index; i++)
            curNode = curNode.nextNode;
        curNode.studentData.printData();
    }

    public void printAllStudents() {
        if (head != null) {
            Node curNode = head;
            for (int i = 0; i < size; i++) {
                curNode.studentData.printData();
                curNode = curNode.nextNode;
            }
        }
    }

    public void clear() {
        this.head = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }
}
