package main.prac_24.number_1;

public interface ComplexAbstractFactory {
    ComplexNumber createComplex();
    ComplexNumber createComplex(int real, int image);
}
