package main.prac_bonus_MVC.number_2;

public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee("Иван Иванов", 500.0, 160);
        EmployeeView view = new EmployeeView();

        EmployeeController controller = new EmployeeController(employee, view);

        controller.updateView();

        controller.setHoursWorked(170);
        controller.setHourlyRate(550);

        controller.updateView();
    }
}
