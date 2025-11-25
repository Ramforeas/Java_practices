package main.prac_4.number_2;

class Person {
    private String fullName;
    private int age;

    public void move() {
        System.out.println(this.fullName + " идет");
    }

    public void talk() {
        System.out.println(this.fullName + " говорит");
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public Person() {
        this.fullName = "";
        this.age = 0;
    }

    @Override
    public String toString() {
        return String.format("Объект Person с полями\nИмя: %s\nВозраст: %d", this.fullName, this.age);
    }
}

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person();
        Person person2 = new Person("Роман", 19);
        System.out.println(person2);
        System.out.println(person1);
    }
}


