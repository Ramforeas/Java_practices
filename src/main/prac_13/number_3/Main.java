package main.prac_13.number_3;

import java.util.StringTokenizer;

class Address {
    private String country;
    private String region;
    private String city;
    private String street;
    private String house;
    private String building;
    private String apartment;

    public void parseUsingSplit(String input) {
        String[] parts = input.split(",");
        if (parts.length != 7) {
            System.out.println("Ошибка: ожидалось 7 элементов, найдено " + parts.length);
            return;
        }

        country = parts[0].trim();
        region = parts[1].trim();
        city = parts[2].trim();
        street = parts[3].trim();
        house = parts[4].trim();
        building = parts[5].trim();
        apartment = parts[6].trim();
    }

    public void parseUsingTokenizer(String input) {
        StringTokenizer tokenizer = new StringTokenizer(input, ",.;");
        if (tokenizer.countTokens() != 7) {
            System.out.println("Ошибка: ожидалось 7 элементов, найдено " + tokenizer.countTokens());
            return;
        }

        country = tokenizer.nextToken().trim();
        region = tokenizer.nextToken().trim();
        city = tokenizer.nextToken().trim();
        street = tokenizer.nextToken().trim();
        house = tokenizer.nextToken().trim();
        building = tokenizer.nextToken().trim();
        apartment = tokenizer.nextToken().trim();
    }

    @Override
    public String toString() {
        return String.format(
                "Страна: %s, Регион: %s, Город: %s, Улица: %s, Дом: %s, Корпус: %s, Квартира: %s",
                country, region, city, street, house, building, apartment
        );
    }
}


class Main {
    public static void main(String[] args) {
        Address address1 = new Address();
        address1.parseUsingSplit("Россия, Московская область, Москва, Арбат, 12, 1, 45");
        System.out.println("1. " + address1);

        Address address2 = new Address();
        address2.parseUsingSplit("Беларусь, Минская область, Минск, Независимости, 5, 2, 10");
        System.out.println("2. " + address2);

        Address address3 = new Address();
        address3.parseUsingTokenizer("Германия; Бавария; Мюнхен; Карлплац; 7; 1; 15");
        System.out.println("3. " + address3);

        Address address4 = new Address();
        address4.parseUsingTokenizer("Франция.Иль-де-Франс.Париж.Елисейские поля.8.3.27");
        System.out.println("4. " + address4);
    }
}