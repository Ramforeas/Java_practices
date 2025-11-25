package main.prac_13.number_6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    public static String getLine(String content) {
        StringBuilder stringBuilder = new StringBuilder();
        List<String> words = Arrays.stream(content.split(" ")).toList();
        HashMap<Character, Integer> out = new HashMap<>();
        HashMap<Character, Integer> in = new HashMap<>();

        for (String word : words) {
            char first = Character.toLowerCase(word.charAt(0));
            char last =Character.toLowerCase(word.charAt(word.length() - 1));
            in.put(last, in.getOrDefault(last, 0) + 1);
            out.put(first, out.getOrDefault(first, 0) + 1);
        }

        char startLetter = '0';

        for (char letter : out.keySet()) {
            int countOut = out.getOrDefault(letter, 0);
            int countIn = in.getOrDefault(letter, 0);
            if (countOut - countIn == 1) {
                startLetter = Character.toLowerCase(letter);
                break;
            }
        }

        if (startLetter == '0') startLetter = Character.toLowerCase(words.get(0).charAt(0));

        String startWord = "";
        for (String word : words) {
            if (Character.toLowerCase(word.charAt(0)) == startLetter) {
                startWord = word;
                break;
            }
        }

        stringBuilder.append(startWord + " ");
        int index = words.indexOf(startWord);
        String startWith, endWith = startWord.substring(startWord.length() - 1);
        String[] wordsArr = words.toArray(String[]::new);
        String temp = wordsArr[index];
        wordsArr[index] = wordsArr[0];
        wordsArr[0] = temp;

        for (int i = 0; i < wordsArr.length - 1; i++) {
            for (int j = i + 1; j < wordsArr.length; j++) {
                startWith = wordsArr[j].substring(0, 1).toLowerCase();
                if (startWith.equals(endWith)) {
                    endWith = wordsArr[j].substring(wordsArr[j].length() - 1).toLowerCase();
                    stringBuilder.append(wordsArr[j] + " ");
                    String temp1 = wordsArr[j];
                    wordsArr[j] = wordsArr[i + 1];
                    wordsArr[i + 1] = temp1;
                    break;
                }
            }
        }

        return stringBuilder.toString();
    }

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        String path = "C:\\Users\\USER\\Desktop\\Практика №13 (Java)\\text.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String content = reader.readLine();
            System.out.println(getLine(content));
        }
    }
}

//String[] words = content.trim().split(" ");
//StringBuilder stringBuilder = new StringBuilder();
//String endWith = words[0].substring(words[0].length() - 1).toLowerCase();
//        stringBuilder.append(words[0] + " ");
//int count = 0;
//
//        for (int i = 0; i < words.length - 1; i++) {
//        for (int j = i + 1; j < words.length; j++) {
//String startWith = words[j].substring(0,1).toLowerCase();
//                if (startWith.equals(endWith)) {
//endWith = words[j].substring(words[j].length() - 1).toLowerCase();
//                    stringBuilder.append(words[j] + " ");
//String temp = words[j];
//words[j] = words[i + 1];
//words[i + 1] = temp;
//count++;
//        break;
//        }
//        }
//        }
//        if (count < words.length) {
//        for (int i = count + 1; i < words.length; i++) {
//        stringBuilder.append(words[i] + " ");
//            }
//                    }
//
//                    return stringBuilder.toString();
