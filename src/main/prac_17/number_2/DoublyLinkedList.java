package main.prac_17.number_2;

import main.prac_17.Student;

public class DoublyLinkedList {
    private Node head;
    private Node tail;
    private int size;

    public DoublyLinkedList() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    private class Node {
        private Student studentData;
        private Node nextNode;
        private Node prevNode;

        public Node(Student student) {
            this.studentData = student;
            this.nextNode = null;
            this.prevNode = null;
        }
    }

    public void add(Student student) {
        if (size == 0) {
            head = new Node(student);
            tail = head;
        }
        else {
            tail.nextNode = new Node(student);
            tail.nextNode.prevNode = tail;
            tail = tail.nextNode;
        }
        size++;
    }

    public void insert(int index, Student student) {
        if (index > size || index < 0) throw new RuntimeException("Неправильный индекс!");
        else if (index == size) this.add(student);
        else {
            Node newNode = new Node(student);
            if (index == 0) {
                newNode.nextNode = head;
                head.prevNode = newNode;
                head = newNode;
            }
            else {
                Node curNode = findNode(index);
                newNode.nextNode = curNode;
                newNode.prevNode = curNode.prevNode;
                curNode.prevNode.nextNode = newNode;
                curNode.prevNode = newNode;
            }
            size++;
        }
    }

    public void pop() {
        if (size == 0)
            return;
        if (size > 1) {
            tail = tail.prevNode;
            tail.nextNode = null;
        }
        else if (size == 1) {
            head = null;
            tail = null;
        }
        size--;
    }

    public void remove(int index) {
        if (index >= size || index < 0) throw new RuntimeException("Неправильный индекс!");
        else if (index == size - 1 || size == 1) this.pop();
        else {
            if (index == 0) {
                head = head.nextNode;
                head.prevNode = null;
                size--;
                return;
            }
            else {
                Node curNode = findNode(index);
                curNode.nextNode.prevNode = curNode.prevNode;
                curNode.prevNode.nextNode = curNode.nextNode;
                curNode.nextNode = null;
                curNode.prevNode = null;
            }
            size--;
        }
    }

    public void printStudent(int index) {
        if (index > size || index < 0) throw new RuntimeException("Неправильный индекс!");
        Node curNode = findNode(index);
        curNode.studentData.printData();
    }

    private Node findNode(int index) {
        Node curNode = null;
        if (index <= size / 2) {
            curNode = head;
            for (int i = 0; i < index; i++)
                curNode = curNode.nextNode;
        }
        else {
            curNode = tail;
            for (int i = size - 1; i > index; i--)
                curNode = curNode.prevNode;
        }
        return curNode;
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
        this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }
}
