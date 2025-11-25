package main.prac_18.number_6;

class ThrowsDemo {
    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException ex) {
            System.out.println("Выброшено исключение!");
            System.out.println("Сообщение: " + ex.getMessage());
        }
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }
}

public class Main {
    public static void main(String[] args) {
        ThrowsDemo ex1 = new ThrowsDemo();
        ex1.printMessage(null);
    }
}
