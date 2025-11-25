package main.prac_18.number_5;

class ThrowsDemo {
   public void getDetails(String key) {
       try {
           if (key == null) {
               throw new NullPointerException("null key in getDetails");
           }
           // do something with the key

       } catch (NullPointerException e) {
           System.out.println("Исключение перехвачено внутри метода:");
           System.out.println("Сообщение: " + e.getMessage());
       }
    }
}

public class Main {
    public static void main(String[] args) {
        ThrowsDemo ex1 = new ThrowsDemo();
        ex1.getDetails(null);
    }
}
