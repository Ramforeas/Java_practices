package main.prac_26.number_3;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IterSinglyLinkedList<T> implements Iterable<T> {
    private Node head;
    private int size;

    public IterSinglyLinkedList() {
        this.size = 0;
        this.head = null;
    }

    private class Node {
        private T data;
        private Node nextNode;

        public Node(T data) {
            this.data = data;
            this.nextNode = null;
        }
    }

    public void add(T data) {
        if (size == 0) {
            head = new Node(data);
        }
        else {
            Node curNode = head;
            while (curNode.nextNode != null) curNode = curNode.nextNode;
            curNode.nextNode = new Node(data);
        }
        size++;
    }

    public void insert(int index, T data) {
        if (index > size || index < 0) throw new RuntimeException("Неправильный индекс!");
        else if (index == size) this.add(data);
        else {
            Node curNode = head;
            if (index == 0) {
                head = new Node(data);
                head.nextNode = curNode;
                size++;
                return;
            }

            for (int i = 0; i < index - 1; i++)
                curNode = curNode.nextNode;

            Node newNode = new Node(data);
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

    public void printAllElements() {
        Node curNode = head;
        while (curNode.nextNode != null) {
            System.out.println(curNode.data);
            curNode = curNode.nextNode;
        }
        System.out.println(curNode.data);
    }

    public void clear() {
        this.head = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }



    @Override
    public Iterator<T> iterator() {
        return new SinLinkIterator();
    }

    private class SinLinkIterator implements Iterator<T> {
        private Node curNode = head;

        @Override
        public boolean hasNext() {
            return curNode != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T data = curNode.data;
            curNode = curNode.nextNode;
            return data;
        }
    }
}

