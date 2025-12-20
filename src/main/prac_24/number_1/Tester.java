package main.prac_24.number_1;

public class Tester {
    public static void main(String[] args) {
        ConctreteComplexFactory factory = new ConctreteComplexFactory();

        ComplexNumber num1 = factory.createComplex();
        ComplexNumber num2 = factory.createComplex(5,8);

        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);
    }
}
