package main.prac_bonus_MVC.number_3;

public class Main {
    public static void main(String[] args) {
        CalcModel model = new CalcModel();
        CalcView view = new CalcView();
        CalcController controller = new CalcController(view, model);

        controller.start();
    }
}
