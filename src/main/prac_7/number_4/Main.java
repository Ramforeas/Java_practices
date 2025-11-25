package main.prac_7.number_4;

interface MathCalculable {
    final double PI = Math.PI;
    double pow(double val, double pw);
    double complexMod(double real, double image);
}

class MathFunc implements  MathCalculable {

    @Override
    public double pow(double val, double pw) {
        return Math.pow(val, pw);
    }

    @Override
    public double complexMod(double real, double image) {
        return Math.sqrt(pow(real, 2) + pow(image, 2));
    }
}


public class Main {
    public static void main(String[] args) {
        MathCalculable mt = new MathFunc();
        System.out.println(mt.complexMod(3, 4));
        System.out.println(mt.pow(5,3));
        System.out.println(MathCalculable.PI);
    }
}
