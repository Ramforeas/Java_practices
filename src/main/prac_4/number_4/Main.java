package main.prac_4.number_4;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

enum Mode {
    CATALOGS,
    SHOPPING_CART,
    BUY,
    EXIT,
    RESTART,
}

enum Catalogs {
    SPORT,
    FOOD,
    ELECTRONICS
}

enum Food {
    APPLE,
    CHICKEN,
    TEA
}

enum Sport {
    BIKE,
    BALL,
    SNOWBOARD
}

enum Electronics {
    TV,
    SMARTPHONE,
    NOTEBOOK
}

class User {
    private String login;
    private String password;
    private ArrayList<String> busket;

    public User(String login, String password) {
        this.login = login;
        this.password = password;
        this.busket = new ArrayList<>();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public ArrayList<String> getBusket() {
        return this.busket;
    }

    public String printBasket() {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < busket.size(); i++) {
            str.append((i + 1) + ". " + busket.get(i) + "\n");
        }
        return str.toString();
    }

    public void addItem(String item) {
        busket.add(item);
    }
}


public class Main {
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<>();

        Mode mode = null;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Для начала необходимо авторизироваться!");

        while (true) {
            System.out.print("\nВведите логин:\t");
            String login = scanner.nextLine();
            System.out.print("Введите пароль:\t");
            String password = scanner.nextLine();

            if (users.stream().anyMatch(el -> el.getLogin().equals(login) &&
                    el.getPassword().equals(password))) {
                User curUser = users.stream().
                        filter(el -> el.getLogin().
                                equals(login)).collect(Collectors.toList()).get(0);

                Catalogs catalog = null;
                mode = Mode.RESTART;

                while (mode != Mode.EXIT) {
                    switch (mode) {
                        case RESTART:
                            System.out.println("\nВыберите номер операции:\n" +
                                    "1. Просмотр списка каталогов товаров\n" +
                                    "2. Выбор товара в корзину\n" +
                                    "3. Покупка товаров, находящихся в корзине\n" +
                                    "4. Выйти из аккаунта");
                            mode = Mode.values()[Integer.parseInt(scanner.nextLine()) - 1];
                            break;

                        case CATALOGS:
                            System.out.println("\nВыберите каталог\n" +
                                    "1. Спортивные товары\n" +
                                    "2. Еда\n" +
                                    "3. Электроника");
                            catalog = Catalogs.values()[Integer.parseInt(scanner.nextLine()) - 1];
                            mode = Mode.SHOPPING_CART;
                            break;

                        case SHOPPING_CART:
                            if (catalog != null) {
                                System.out.println("\nВыберете, какой товар хотите добавить в корзину:");
                                String item = null;
                                switch (catalog) {
                                    case FOOD:
                                        System.out.println("1. Яблоко\n" +
                                                "2. Курица\n" +
                                                "3. Чай");
                                        Food food = Food.values()[Integer.parseInt(scanner.nextLine()) - 1];
                                        curUser.addItem(food.name());
                                        break;
                                    case SPORT:
                                        System.out.println("1. Велосипед\n" +
                                                "2. Мяч\n" +
                                                "3. Сноутборд");
                                        Sport sport = Sport.values()[Integer.parseInt(scanner.nextLine()) - 1];
                                        curUser.addItem(sport.name());
                                        break;
                                    case ELECTRONICS:
                                        System.out.println("1. Телевизор\n" +
                                                "2. Смартфон\n" +
                                                "3. Ноутбук");
                                        Electronics electronics = Electronics.values()[Integer.parseInt(scanner.nextLine()) - 1];
                                        curUser.addItem(electronics.name());
                                        break;
                                }
                                mode = Mode.RESTART;
                                catalog = null;
                            }
                            else {
                                mode = Mode.CATALOGS;
                            }
                            break;

                        case BUY:
                            if (curUser.getBusket().size() > 0) {
                                System.out.printf("Выберите товар из вышей корзины, который хотите купить:\n%s",
                                        curUser.printBasket());
                                Integer in = Integer.parseInt(scanner.nextLine()) - 1;
                                String item = curUser.getBusket().get(in);
                                System.out.printf("Товар %s был куплен и удален из корзины!\n", item);
                                curUser.getBusket().remove(item);

                                System.out.println("Текущий соства корзины: ");
                                System.out.println(curUser.printBasket());
                            }
                            else {
                                System.out.println("Корзина пуста");
                            }
                            mode = Mode.RESTART;
                            break;
                    }
                }
            }
            else {
                System.out.println("\nОшибка при авторизации!\n" +
                        "1. Создать аккаунт\n" +
                        "2. Попробовать еще раз зайти в аккаунт");

                if (Integer.parseInt(scanner.nextLine()) == 1) {
                    System.out.print("\nПридумайте логин: ");
                    String log = scanner.nextLine();
                    System.out.print("Придумайте пароль: ");
                    String pass = scanner.nextLine();
                    users.add(new User(log, pass));
                    System.out.println("Аккаунт успешно создан!");
                }
            }
        }
    }
}
