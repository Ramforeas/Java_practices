package main.prac_17.number_3;

import main.prac_17.Student;

public class CircularSinglyLinkedList {
    private Node head;
    private int size;

    public CircularSinglyLinkedList() {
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
        Node newNode = new Node(student);

        if (size == 0) {
            head = newNode;
            head.nextNode = head;
        } else {
            Node curNode = head;
            while (curNode.nextNode != head) {
                curNode = curNode.nextNode;
            }
            curNode.nextNode = newNode;
            newNode.nextNode = head;
        }
        size++;
    }

    public void insert(int index, Student student) {
        if (index > size || index < 0) throw new RuntimeException("Неправильный индекс!");

        if (index == size) {
            this.add(student);
            return;
        }

        Node newNode = new Node(student);

        if (index == 0) {
            if (size == 0) {
                add(student);
            } else {
                Node lastNode = head;
                while (lastNode.nextNode != head) {
                    lastNode = lastNode.nextNode;
                }

                newNode.nextNode = head;
                head = newNode;
                lastNode.nextNode = head;
            }
        } else {
            Node curNode = head;
            for (int i = 0; i < index - 1; i++) {
                curNode = curNode.nextNode;
            }

            newNode.nextNode = curNode.nextNode;
            curNode.nextNode = newNode;
        }
        size++;
    }

    public void pop() {
        if (size == 0) return;

        if (size == 1) {
            head = null;
        } else {
            Node curNode = head;
            while (curNode.nextNode.nextNode != head) {
                curNode = curNode.nextNode;
            }
            curNode.nextNode = head;
        }
        size--;
    }

    public void remove(int index) {
        if (index >= size || index < 0) throw new RuntimeException("Неправильный индекс!");

        if (size == 1) {
            head = null;
        } else if (index == 0) {
            Node lastNode = head;
            while (lastNode.nextNode != head) {
                lastNode = lastNode.nextNode;
            }
            head = head.nextNode;
            lastNode.nextNode = head;
        } else {
            Node curNode = head;
            for (int i = 0; i < index - 1; i++) {
                curNode = curNode.nextNode;
            }
            curNode.nextNode = curNode.nextNode.nextNode;
        }
        size--;
    }

    public void printStudent(int index) {
        if (index >= size || index < 0) throw new RuntimeException("Неправильный индекс!");

        Node curNode = head;
        for (int i = 0; i < index; i++) {
            curNode = curNode.nextNode;
        }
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