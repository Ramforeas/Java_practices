package main.prac_20.number_5;

public class Tester {
    public static void main(String[] args) {
        int[][] a = {
                {5,3,7,8},
                {2,6,1,0},
                {6,3,0,9},
        };

        int[][] b = {
                {10,3,7,8},
                {1,4,1,0},
                {3,3,0,2},
        };


    }

    public static <T> void printMatrix(T[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println("]");
        }
    }
}
