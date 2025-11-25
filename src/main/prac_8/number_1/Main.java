package main.prac_8.number_1;

public class Main {
    public static void recur(int n, int curNum) {
        for (int i = 0; i < curNum; i++) {
            if (n == 0) return;
            System.out.print(curNum + " ");
            n--;
        }
        recur(n, curNum + 1);
    }

    public static void main(String[] args) {
        recur(12, 1);
    }
}
