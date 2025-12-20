package main.prac_20.number_5;

public class Matrix<T> {
    private T[][] data;
    private int rows;
    private int cols;

    public Matrix(T[][] data) {
        this.data = data;
        this.rows = data.length;
        this.cols = data[0].length;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public T get(int i, int j) {
        return data[i][j];
    }

    public Matrix<T> transpose() {
        T[][] result = (T[][]) new Object[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = data[i][j];
            }
        }

        return new Matrix<>(result);
    }
}



