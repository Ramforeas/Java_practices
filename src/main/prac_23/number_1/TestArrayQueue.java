package main.prac_23.number_1;

public class TestArrayQueue {
    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue();
        q.enqueue(5);
        q.enqueue(2);
        q.enqueue(9);

        System.out.print("Очередь после добавления трех элементов: ");
        System.out.println("[5 2 9]");
        System.out.print("Первый элемент после удаления одного элемента '" + q.dequeue() + "': ");
        System.out.println(q.element());
        System.out.print("Текущий размер очереди: ");
        System.out.println(q.size());
    }
}

