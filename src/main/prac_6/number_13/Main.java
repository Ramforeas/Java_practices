package main.prac_6.number_13;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

interface ISubject {
    void attach(IObserver observer);
    void detach(IObserver observer);
    void update();
}

interface IObserver {
    void ChangedListener(StringBuilder stringBuilder);
}

class StringBuilderBoost implements ISubject {
    private StringBuilder stringBuilder;
    private ArrayList<IObserver> observers = new ArrayList<>();

    public StringBuilderBoost(String str) {this.stringBuilder = new StringBuilder(str);}
    public StringBuilderBoost() {this.stringBuilder = new StringBuilder();}

    public StringBuilder getContent() { return this.stringBuilder; }
    public void append(String text) {
        stringBuilder.append(text);
        update();
    }
    public void insert(int pos, String text) {
        stringBuilder.insert(pos, text);
        update();
    }
    public void delete(int start, int end) {
        stringBuilder.delete(start, end);
        update();
    }

    @Override
    public void attach(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void update() {
        for (IObserver observer : observers) {
            observer.ChangedListener(this.getContent());
        }
    }
}

class AutoSaver implements IObserver {
    private String fileName;

    public AutoSaver(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void ChangedListener(StringBuilder stringBuilder){
        try (FileWriter writer = new FileWriter(this.fileName)) {
            writer.write(stringBuilder.toString());
        }
        catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}

class TextStatistics implements IObserver {
    @Override
    public void ChangedListener(StringBuilder stringBuilder) {
        int digital = 0;
        int letters = 0;
        String str = stringBuilder.toString();

        for (Character sym : str.toCharArray()) {
            if (Character.isDigit(sym)) digital++;
            else if (Character.isAlphabetic(sym)) letters++;
        }

        System.out.printf("Строка %s имеет следующий состав:\n" +
                "Количество букв: %d\n" +
                "Количество цифр: %d\n" +
                "Количество слов: %d\n" +
                "Общая длина строки: %d\n",
                str, letters, digital, str.split(" ").length, str.length());
    }
}


public class Main {
    public static void main(String[] args) {
        StringBuilderBoost stringBuilderBoost = new StringBuilderBoost();
        AutoSaver saver = new AutoSaver("C:\\Users\\USER\\Desktop\\Практика №6 (Java)\\StrBuild.txt");
        TextStatistics statistics = new TextStatistics();

        stringBuilderBoost.attach(saver);
        stringBuilderBoost.attach(statistics);

        stringBuilderBoost.append("Hell353o vfr eve Wo44rld");
        stringBuilderBoost.delete(4,7);
    }
}
