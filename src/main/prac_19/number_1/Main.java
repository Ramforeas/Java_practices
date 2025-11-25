package main.prac_19.number_1;

class InvalidINNException extends Exception {
    public InvalidINNException(String message) {
        super(message);
    }

    public InvalidINNException(String message, Throwable cause) {
        super(message, cause);
    }
}

class Client {
    private String fullName;
    private String inn;

    public Client(String fullName, String inn) {
        this.fullName = fullName;
        this.inn = inn;
    }

    public String getFullName() {
        return fullName;
    }

    public String getINN() {
        return inn;
    }
}

class INNValidator {

    public static boolean validateINN(String inn) throws InvalidINNException {
        if (inn == null || inn.trim().isEmpty()) {
            throw new InvalidINNException("ИНН не может быть пустым");
        }

        inn = inn.trim();

        if (inn.length() != 12) {
            throw new InvalidINNException("ИНН должен содержать 12 цифр. Введено: " + inn.length());
        }

        if (!inn.matches("\\d+")) {
            throw new InvalidINNException("ИНН должен содержать только цифры");
        }

        if (!validate12DigitINN(inn))
            throw new InvalidINNException("ИНН не прошел проверку контрольной суммы");

        return true;
    }

    private static boolean validate12DigitINN(String inn) {
        int[] coefficients1 = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int sum1 = 0;

        for (int i = 0; i < 10; i++) {
            sum1 += Character.getNumericValue(inn.charAt(i)) * coefficients1[i];
        }

        int controlNumber1 = sum1 % 11;
        if (controlNumber1 == 10) {
            controlNumber1 = 0;
        }

        int[] coefficients2 = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int sum2 = 0;

        for (int i = 0; i < 11; i++) {
            sum2 += Character.getNumericValue(inn.charAt(i)) * coefficients2[i];
        }

        int controlNumber2 = sum2 % 11;
        if (controlNumber2 == 10) {
            controlNumber2 = 0;
        }

        int lastDigit1 = Character.getNumericValue(inn.charAt(10));
        int lastDigit2 = Character.getNumericValue(inn.charAt(11));

        return controlNumber1 == lastDigit1 && controlNumber2 == lastDigit2;
    }
}

public class Main {
    public static void main(String[] args) {
        Client[] clients = {
                new Client("Петров Петр Петрович", "500100732259"), // Валидный 12-значный ИНН
                new Client("Владимиров Дмитрий Иванович", "500100732258"), // Ошибка в контрольной сумме
                new Client("", ""), // Пустой ИНН
                new Client("Козлова Мария Александровна", "123abc456148"), // ИНН с буквами
                new Client("Королев Дмитрий Алексеевич", "123") // Слишком короткий ИНН
        };

        for (Client client : clients) {
            try {
                System.out.println("\n" + "=".repeat(50));
                System.out.println("Оформление заказа для: " + client.getFullName());
                System.out.println("Проверка ИНН: " + client.getINN());
                INNValidator.validateINN(client.getINN());
                System.out.println("ИНН валиден. Заказ успешно оформлен!");
            } catch (InvalidINNException e) {
                System.out.println("Ошибка при оформлении заказа: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Неожиданная ошибка: " + e.getMessage());
            }
        }
    }
}