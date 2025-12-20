package main.prac_24.number_1;

public class ConctreteComplexFactory implements ComplexAbstractFactory{
    @Override
    public ComplexNumber createComplex() {
        return new Complex(0,0);
    }

    @Override
    public ComplexNumber createComplex(int real, int image) {
        return new Complex(real, image);
    }
}
