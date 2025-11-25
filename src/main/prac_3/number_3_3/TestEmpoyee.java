package main.prac_3.number_3_3;

import java.util.ArrayList;

class Employee {
    private String fullName;
    private double salary;

    public Employee(String fullName, double salary) {
        this.fullName = fullName;
        this.salary = salary;
    }

    public Employee() {
        this.fullName = "";
        this.salary = 0.0;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

class Report {
    public static void generateReport(ArrayList<Employee> employees) {
       for (Employee employee : employees) {
           System.out.printf("Сотрудник %s имеет зарплату %10.2f%n", employee.getFullName(), employee.getSalary());
       }
    }
}

public class TestEmpoyee {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>() {{
            add(new Employee("Иван Владимиров", 538853.4353));
            add(new Employee("Роман Краснов", 12345.6784));
            add(new Employee("Дмитрий Лихов", 858.5));
        }};

        Report.generateReport(employees);
    }
}
