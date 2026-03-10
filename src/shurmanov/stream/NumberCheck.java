package shurmanov.stream;


import java.nio.file.*;
import java.io.IOException;
import java.util.*;
import java.util.stream.*;

public class NumberCheck {

    public static void test() {
        String filename = "src/shurmanov/stream/input.txt"; // путь к файлу

        try (Stream<String> lines = Files.lines(Paths.get(filename))) {

            Map<Integer, List<String>> grouped = lines
                    // Оставляем только строки с номером
                    .filter(s -> s.contains(":") && !s.endsWith(":"))
                    // Разбиваем строку на [имя, номер]
                    .map(s -> s.split(":"))
                    // Приводим к паре (имя, номер)
                    .map(arr -> new AbstractMap.SimpleEntry<>(
                            capitalize(arr[0].trim()),               // имя с первой заглавной
                            Integer.parseInt(arr[1].trim())          // номер как int
                    ))
                    // Группируем по номеру
                    .collect(Collectors.groupingBy(
                            Map.Entry::getValue,
                            Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                    ));

            System.out.println(grouped);

        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0,1).toUpperCase() + s.substring(1).toLowerCase();
    }
}