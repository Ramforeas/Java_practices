package main.prac_24.number_1;

public class Complex implements ComplexNumber {
    private double real;
    private double imaginary;

    public Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    @Override
    public double getReal() {
        return real;
    }

    @Override
    public double getImaginary() {
        return imaginary;
    }

    public String toString() {
        return real + " + " + imaginary + "i";
    }
}
