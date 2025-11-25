package main.prac_2.number_4;

import java.util.ArrayList;
import java.util.Scanner;

class Shop {
    private ArrayList<String> computers;
    public Shop() {
        computers = new ArrayList<>();
    }

    public void addComputer(String model) {
        computers.add(model);
        System.out.println("Компьютер успешно добавлен!");
    }

    public void removeComputer(String model) {
        computers.remove(model);
        System.out.println("Компьютер удален");
    }

    public void searchComputer(String model) {
        int index = computers.indexOf(model);
        System.out.println(index >= 0 ? "Такой компьютер есть в наличии! Он под номером " + index :
                "Такого компьютера нет в наличии:((");
    }
}

enum Mode {
    WORK,
    INTERRUPT
}

public class TestShop {
    public static void main(String[] args) {
        Shop shop = new Shop();
        Scanner scanner = new Scanner(System.in);
        Mode currMode = Mode.WORK;

        while (currMode != Mode.INTERRUPT) {
            System.out.println("Введите номер операции:\n" +
                    "1.Добавить компьютер\n" +
                    "2.Удалить компьютер\n" +
                    "3.Поиск компьютера\n" +
                    "4.Завершить работу");
            int oper = Integer.parseInt(scanner.nextLine());

            switch (oper) {
                case 1:
                    System.out.print("Введите модель компьютера: ");
                    shop.addComputer(scanner.nextLine());
                    break;
                case 2:
                    System.out.println("Какой комьютер Вы желаете удалить?");
                    shop.removeComputer(scanner.nextLine());
                    break;
                case 3:
                    System.out.println("Наличие какого комьютера Вы хотите уточнить?");
                    shop.searchComputer(scanner.nextLine());
                    break;
                case 4:
                    currMode = Mode.INTERRUPT;
            }
        }
    }

}
