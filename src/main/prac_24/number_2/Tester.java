package main.prac_24.number_2;

public class Tester {
    public static void main(String[] args) {
        Client client = new Client();
        ChairFactory factory = new ChairFactory();

        client.setChair(factory.createFunctionalChair());
        System.out.println("Функциональный стул:\nСумма 5 + 3 = " +
                ((FunctionalChair) client.getChair()).sum(5,3));

        client.setChair(factory.createVictorianChair(78));
        System.out.println("\nВикторианский стул:\nВозраст: " +
                ((VictorianChair)client.getChair()).getAge());

        System.out.println("\nМетод класса Client 'sit()':");
        client.sit();
    }
}
