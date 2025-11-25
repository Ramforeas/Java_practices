package main.prac_4.number_1;

enum Seasons {
    WINTER(-20.3, "ЗИМА"),
    SPRING(5.7, "ВЕСНА"),
    SUMMER(22.0, "ЛЕТО"),
    AUTUMN(8.5, "ОСЕНЬ");

    private double avarTemp;
    private String rusName;

    private Seasons(double temp, String rusName) {
        this.avarTemp = temp;
        this.rusName = rusName;
    }

    public double getAvarTemp() {
        return avarTemp;
    }

    public String getDescription() {
        if (this == SUMMER) return "Теплое время года!";
        else return "Холодное время года!";
    }

    public String getRusName() {
        return rusName;
    }
}

public class Main {
    public static void getInfo(Seasons season) {
        switch (season){
            case WINTER -> System.out.println("Я люблю ЗИМУ!");
            case SPRING -> System.out.println("Я люблю ВЕСНУ!");
            case SUMMER -> System.out.println("Я люблю ЛЕТО!");
            case AUTUMN -> System.out.println("Я люблю ОСЕНЬ!");
            default -> System.out.println("Неизвестное время года!");
        }
    }

    public static void main(String[] args) {

        for (Seasons season : Seasons.values()) {
            System.out.println("=========================");
            System.out.printf("Время года: %s%n" +
                    "Средняя температура: %s%n" +
                    "Описание: %s%n", season.getRusName(), season.getAvarTemp(), season.getDescription());
        }

        getInfo(Seasons.SUMMER);
    }
}
