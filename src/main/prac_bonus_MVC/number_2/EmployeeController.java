package main.prac_bonus_MVC.number_2;

public class EmployeeController {
    private Employee model;
    private EmployeeView view;

    public EmployeeController(Employee model, EmployeeView view) {
        this.model = model;
        this.view = view;
    }

    public void setEmployeeName(String name) {
        model.setName(name);
    }

    public String getEmployeeName() {
        return model.getName();
    }

    public void setHourlyRate(double hourlyRate) {
        model.setHourlyRate(hourlyRate);
    }

    public double getHourlyRate() {
        return model.getHourlyRate();
    }

    public void setHoursWorked(int hours) {
        model.setHoursWorked(hours);
    }

    public int getHoursWorked() {
        return model.getHoursWorked();
    }

    public double getSalary() {
        return model.calculateSalary();
    }

    public void updateView() {
        view.printEmployeeInfo(
                model.getName(),
                model.getHourlyRate(),
                model.getHoursWorked(),
                model.calculateSalary()
        );
    }
}
