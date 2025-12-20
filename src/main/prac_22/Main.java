package main.prac_22;

public class Main {
    public static void main(String[] args) {
        RPNCalcModel model = new RPNCalcModel();
        RPNCalcView view = new RPNCalcView();
        RPNCalcController controller = new RPNCalcController(view, model);

        controller.start();
    }
}
