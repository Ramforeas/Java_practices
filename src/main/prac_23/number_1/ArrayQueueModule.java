package main.prac_23.number_1;

public class ArrayQueueModule {

    // Инвариант:
    // 0 <= size <= elements.length
    private static Object[] elements = new Object[10];
    private static int front = 0;
    private static int size = 0;

    // Пред: size < elements.length
    // Пост: size увеличен на 1, элемент добавлен
    public static void enqueue(Object x) {
        ensureCapacity(size + 1);
        elements[(front + size) % elements.length] = x;
        size++;
    }

    // Пред: size > 0
    // Пост: size уменьшен на 1, возвращён первый элемент
    public static Object dequeue() {
        Object result = element();
        elements[front] = null;
        front = (front + 1) % elements.length;
        size--;
        return result;
    }

    // Пред: size > 0
    // Пост: очередь не изменяется
    public static Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return elements[front];
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    // Пост: очередь пуста
    public static void clear() {
        elements = new Object[10];
        front = 0;
        size = 0;
    }

    private static void ensureCapacity(int capacity) {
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

