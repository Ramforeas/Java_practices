package main.prac_13.number_1;

public class Main {

    public static void analyzeString(String str) {
        System.out.println("Исходная строка: \"" + str + "\"");

        if (!str.isEmpty()) {
            System.out.println("2. Последний символ строки: '" + str.charAt(str.length() - 1) + "'");
        } else {
            System.out.println("2. Строка пустая, невозможно получить последний символ");
        }

        System.out.println("3. Строка заканчивается на '!!!': " + str.endsWith("!!!"));

        System.out.println("4. Строка начинается с 'I like': " + str.startsWith("I like"));

        System.out.println("5. Строка содержит 'Java': " + str.contains("Java"));

        int javaPosition = str.indexOf("Java");
        System.out.println("6. Позиция подстроки 'Java': " + javaPosition);

        String replacedString = str.replace('a', 'o');
        System.out.println("7. После замены 'а' на 'о': \"" + replacedString + "\"");


        System.out.println("8. В верхнем регистре: \"" + str.toUpperCase() + "\"");

        System.out.println("9. В нижнем регистре: \"" + str.toLowerCase() + "\"");

        if (javaPosition != -1) {
            String javaSubstring = str.substring(javaPosition, javaPosition + 4);
            System.out.println("10. Вырезанная подстрока 'Java': \"" + javaSubstring + "\"");
        } else {
            System.out.println("10. Подстрока 'Java' не найдена для вырезания");
        }
    }

    public static void main(String[] args) {
        analyzeString("I like Java!!!");
    }
}
