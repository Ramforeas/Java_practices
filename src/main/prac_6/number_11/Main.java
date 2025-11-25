package main.prac_6.number_11;

interface Convertable {
    void convert(double temp);
}

class ConverterToKelvin implements Convertable {
    @Override
    public void convert(double temp) {
        System.out.println(temp + " по Цельсию равно " + (temp + 273.15) + " Кельвин");
    }
}

class ConvertToFahrenheit implements Convertable {
    @Override
    public void convert(double temp) {
        System.out.println(temp + " по Цельсию равно " + (temp * 2 * 0.9 + 32) + " Фаренгейт");
    }
}

public class Main {

    public static void printTemp(double temp, Convertable mode) {
        mode.convert(temp);
    }

    public static void main(String[] args) {
        double temp = 20;
        printTemp(20, new ConvertToFahrenheit());
        printTemp(20, new ConverterToKelvin());
    }
}
