package main.prac_bonus_MVC.number_3;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalcModel {
    private ArrayList<Double> digits = new ArrayList<>();
    private ArrayList<Character> operations = new ArrayList<>();
    private String expression;
    private Double result;

    public double calculate(String expr) throws Exception {
        expression = expr;

        checkEx();

        String poolOfOper = "+-/* ";
        if (expression.startsWith("-")) expression = "0" + expression;
        if (!poolOfOper.contains(expression.substring(expression.length() - 1)))
            expression = expression + " ";
        else expression = expression.substring(0, expression.length() - 1) + " ";
        int l = 0;
        int r = 0;
        ArrayList<Double> digits = new ArrayList<>();
        ArrayList<Character> operations = new ArrayList<>();

        while (l < expression.length() - 1) {
            if (poolOfOper.contains(expression.substring(r, r + 1))) {
                digits.add(Double.parseDouble(expression.substring(l, r)));
                operations.add(expression.charAt(r));
                l = r + 1;
            }
            r++;
        }

        operations.removeLast();

        for (int i = 0; i < operations.size(); i++) {
            char op = operations.get(i);
            if (op == '*' || op == '/') {
                double a = digits.get(i);
                double b = digits.get(i + 1);
                double res = (op == '*') ? a * b : a / b;

                digits.set(i, res);
                digits.remove(i + 1);
                operations.remove(i);
                i--;
            }
        }

        result = digits.get(0);
        for (int i = 0; i < operations.size(); i++) {
            char op = operations.get(i);
            double b = digits.get(i + 1);
            if (op == '+') result += b;
            else if (op == '-') result -= b;
        }
        return result;
    }

    private void checkEx() throws Exception {
        Pattern pattern = Pattern.compile("(-?\\d+(\\.\\d+)?[+\\-/* ]?)*");
        Matcher matcher = pattern.matcher(expression);
        if (!matcher.matches()) {
            throw new Exception("НЕПРАВИЛЬНЫЙ ВВОД ВЫРАЖЕНИЯ");
        }
    }
}
