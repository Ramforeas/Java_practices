package main.prac_13.number_2;

class Person {
    private final String lastName;
    private final String firstName;
    private final String middleName;

    public Person(String lastName, String firstName, String middleName) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
    }

    public Person(String lastName, String firstName) {
        this(lastName, firstName, null);
    }

    public Person(String lastName) {
        this(lastName, null, null);
    }

    public String getFullNameInitials() {
        if (isEmpty(firstName) && isEmpty(middleName)) {
            return lastName;
        }

        if (isEmpty(middleName)) {
            return lastName + " " + getInitial(firstName);
        }

        if (isEmpty(firstName)) {
            return lastName + " " + getInitial(middleName);
        }

        return lastName + " " + getInitial(firstName) + "." + getInitial(middleName) + ".";
    }

    private String getInitial(String name) {
        if (isEmpty(name)) {
            return "";
        }
        return name.substring(0, 1).toUpperCase();
    }

    private boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
}

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Иванов", "Иван", "Иванович");
        Person person2 = new Person("Петров", "Петр");
        Person person3 = new Person("Сидоров");
        Person person4 = new Person("Кузнецов", null, "Алексеевич");

        System.out.println(person1.getFullNameInitials()); // Иванов И.И.
        System.out.println(person2.getFullNameInitials()); // Петров П.
        System.out.println(person3.getFullNameInitials()); // Сидоров
        System.out.println(person4.getFullNameInitials());
    }
}