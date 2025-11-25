package main.prac_20.number_5;

public class MatrixCalc<T> {

    private MatrixCalc() {}

    public static <T> T[][] sum(T[][] mat_1, T[][] mat_2) {
        if (mat_1.length == mat_2.length) {
            for (int i = 0; i < mat_1.length; i++) {
                if (mat_1[i].length == mat_2[i].length);
                throw new RuntimeException("Кол-во стобцов матриц различно!");
            }

            Object[][] result = new Object[mat_1.length][mat_1[0].length];

            for (int i = 0; i < result.length; i++) {
                for (int j = 0; j < result[i].length; j++) {
                    if (mat_1[i][j] instanceof Integer)
                        result[i][j] = (Integer)mat_1[i][j] + (Integer)mat_2[i][j];
                    else if (mat_1[i][j] instanceof Double)
                        result[i][j] = (Double)mat_1[i][j] + (Double)mat_2[i][j];
                    else if (mat_1[i][j] instanceof Float)
                        result[i][j] = (Float)mat_1[i][j] + (Float)mat_2[i][j];
                    else if (mat_1[i][j] instanceof String)
                        result[i][j] = (String)mat_1[i][j] + (String)mat_2[i][j];
                }
            }

            return (T[][])result;
        }
        else throw new RuntimeException("Кол-во строк матриц различно!");

    }
}
