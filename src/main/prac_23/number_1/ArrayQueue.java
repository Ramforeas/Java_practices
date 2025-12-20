package main.prac_23.number_1;

public class ArrayQueue {
    private Object[] elements = new Object[10];
    private int front = 0;
    private int size = 0;

    public void enqueue(Object x) {
        ensureCapacity(size + 1);
        elements[(front + size) % elements.length] = x;
        size++;
    }

    public Object dequeue() {
        Object result = element();
        elements[front] = null;
        front = (front + 1) % elements.length;
        size--;
        return result;
    }

    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return elements[front];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        elements = new Object[10];
        front = 0;
        size = 0;
    }

    private void ensureCapacity(int capacity) {
        if (capacity > elements.length) {
            Object[] newElements = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[(front + i) % elements.length];
            }
            elements = newElements;
            front = 0;
        }
    }
}

