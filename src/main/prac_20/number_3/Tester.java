package main.prac_20.number_3;

public class Tester {
    public static void main(String[] args) {
        Example<String, Dog, Integer> example =
                new Example<>("Hello", new Dog("Rex"), 123);

        System.out.println(example.getValue());
        System.out.println(example.getAnimal().getName());
        System.out.println(example.getOther());
    }
}
