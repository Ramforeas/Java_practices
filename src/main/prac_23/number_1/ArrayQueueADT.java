package main.prac_23.number_1;

public class ArrayQueueADT {
    private Object[] elements = new Object[10];
    private int front = 0;
    private int size = 0;

    public static void enqueue(ArrayQueueADT q, Object x) {
        ensureCapacity(q, q.size + 1);
        q.elements[(q.front + q.size) % q.elements.length] = x;
        q.size++;
    }

    public static Object dequeue(ArrayQueueADT q) {
        Object result = element(q);
        q.elements[q.front] = null;
        q.front = (q.front + 1) % q.elements.length;
        q.size--;
        return result;
    }

    public static Object element(ArrayQueueADT q) {
        if (isEmpty(q)) {
            throw new IllegalStateException("Queue is empty");
        }
        return q.elements[q.front];
    }

    public static int size(ArrayQueueADT q) {
        return q.size;
    }

    public static boolean isEmpty(ArrayQueueADT q) {
        return q.size == 0;
    }

    public static void clear(ArrayQueueADT q) {
        q.elements = new Object[10];
        q.front = 0;
        q.size = 0;
    }

    private static void ensureCapacity(ArrayQueueADT q, int capacity) {
        if (capacity > q.elements.length) {
            Object[] newElements = new Object[q.elements.length * 2];
            for (int i = 0; i < q.size; i++) {
                newElements[i] = q.elements[(q.front + i) % q.elements.length];
            }
            q.elements = newElements;
            q.front = 0;
        }
    }
}

