package main.prac_23.number_2;

public class LinkedQueue extends AbstractQueue {

    private static class Node {
        Object value;
        Node next;

        Node(Object value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;

    public void enqueue(Object x) {
        Node node = new Node(x);
        if (tail != null) {
            tail.next = node;
        }
        tail = node;
        if (head == null) {
            head = node;
        }
        size++;
    }

    public Object dequeue() {
        Object result = element();
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return result;
    }

    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return head.value;
    }
}
