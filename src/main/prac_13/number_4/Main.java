package main.prac_13.number_4;

class Shirt {
    private String id;
    private String model;
    private String color;
    private String size;

    public Shirt(String str) {
        String[] data = str.split(",");
        id = data[0];
        model = data[1];
        color = data[2];
        size = data[3];
    }

    @Override
    public String toString() {
        return String.format("=========================\n" +
                "Номер товара: %s\n" +
                "Товар: %s\n" +
                "Цвет: %s\n" +
                "Размер: %s\n", id, model, color, size);
    }
}

public class Main {
    public static void main(String[] args) {
        String[] shirts = new String[11];
        shirts[0] = "S001,Black Polo Shirt,Black,XL";
        shirts[1] = "S002,Black Polo Shirt,Black,L";
        shirts[2] = "S003,Blue Polo Shirt,Blue,XL";
        shirts[3] = "S004,Blue Polo Shirt,Blue,M";
        shirts[4] = "S005,Tan Polo Shirt,Tan,XL";
        shirts[5] = "S006,Black T-Shirt,Black,XL";
        shirts[6] = "S007,White TShirt,White,XL";
        shirts[7] = "S008,White T-Shirt,White,L";
        shirts[8] = "S009,Green T-Shirt,Green,S";
        shirts[9] = "S010,Orange T-Shirt,Orange,S";
        shirts[10] = "S011,Maroon Polo Shirt,Maroon,S";

        Shirt[] shirts1 = new Shirt[11];
        for (int i = 0; i < shirts1.length; i++) {
            shirts1[i] = new Shirt(shirts[i]);
            System.out.println(shirts1[i]);
        }
    }
}
