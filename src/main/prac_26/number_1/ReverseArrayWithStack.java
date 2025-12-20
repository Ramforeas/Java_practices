package main.prac_26.number_1;

import java.util.Arrays;

public class ReverseArrayWithStack {

    public static void reverse(int[] array) {
        MyStack stack = new MyStack();

        for (int value : array) {
            stack.push(value);
        }

        for (int i = 0; i < array.length; i++) {
            array[i] = stack.pop();
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("До: " + Arrays.toString(arr));
        reverse(arr);
        System.out.println("После: " + Arrays.toString(arr));
    }
}

class MyStack {
    private int[] data;
    private  int size;

    public MyStack() {
        size = 0;
        data = new int[5];
    }

    public void push(int val) {
        if (size + 1 >= data.length) {
            int[] newData = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
        data[size++] = val;
    }

    public int pop() {
        if (size == 0) {
            throw new RuntimeException("Стек пуст!");
        }
        int val = data[size - 1];
        data[size - 1] = 0;
        size--;
        return val;
    }
}
