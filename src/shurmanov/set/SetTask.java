package shurmanov.set;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.util.Set;
import java.util.TreeSet;

public class SetTask {
    public static Set<Character> findDigits(String filename) throws IOException {

        Set<Character> digits = new TreeSet<>();

        BufferedReader reader = new  BufferedReader(new FileReader(filename));
        int ch;

        while ((ch = reader.read()) != -1) {
            char c = (char) ch;

            if (Character.isDigit(c)) {
                digits.add(c);

            }

        }
        reader.close();
        return digits;

    }

    public static void test() {
        try {
            Set<Character> result = findDigits("src/shurmanov/set/input.txt");
            System.out.println("Найденные цифры: " + result);

        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());


        }
    }
}
