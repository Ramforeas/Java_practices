package main.prac_20.number_5;

public class Tester {
    public static void main(String[] args) {
        Integer[][] numbers = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println("Исходная матрица");
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        Matrix<Integer> m = new Matrix<>(numbers);
        Matrix<Integer> t = m.transpose();

        System.out.println("\nТранспонированнная матрица");
        for (int i = 0; i < t.getRows(); i++) {
            for (int j = 0; j < t.getCols(); j++) {
                System.out.print(t.get(i, j) + " ");
            }
            System.out.println();
        }
    }
}

