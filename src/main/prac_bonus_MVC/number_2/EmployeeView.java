package main.prac_bonus_MVC.number_2;

public class EmployeeView {

    public void printEmployeeInfo(String name, double hourlyRate, int hoursWorked, double salary) {
        System.out.println("=== Информация о сотруднике ===");
        System.out.println("Имя: " + name);
        System.out.println("Ставка в час: " + hourlyRate);
        System.out.println("Отработано часов: " + hoursWorked);
        System.out.println("Зарплата: " + salary);
        System.out.println("===============================");
    }
}
