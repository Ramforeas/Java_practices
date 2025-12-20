package main.prac_21.number_3;

public class ArrayElementGetter {
    public static <T> T getElementByIndex(T[] array, int index) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }

        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException(
                    String.format("Индекс %d выходит за границы массива [0, %d]",
                            index, array.length - 1)
            );
        }

        return array[index];
    }

    public static void main(String[] args) {
        String[] strings = {"Java", "Python", "C++", "JavaScript"};
        System.out.println("String элемент по индексу 2: " +
                getElementByIndex(strings, 2));

        Integer[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Integer элемент по индексу 3: " +
                getElementByIndex(numbers, 3));
    }
}
