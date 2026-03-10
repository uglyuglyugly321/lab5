package shurmanov.sourcream;

import java.util.*;

public class SourCream {

    public static void test() {
        List<String> shops = Arrays.asList(
                "Перекресток Короленко 25 120",
                "Пятерочка Ленина 15 100",
                "Магнит Садовая 15 100",
                "Перекресток Мира 20 110",
                "Магнит Ленина 20 110",
                "Пятерочка Садовая 25 130"
        );

        Map<Integer, int[]> fatMap = new HashMap<>();
        fatMap.put(15, new int[]{Integer.MAX_VALUE, 0});
        fatMap.put(20, new int[]{Integer.MAX_VALUE, 0});
        fatMap.put(25, new int[]{Integer.MAX_VALUE, 0});

        // Обработка данных
        for (String line : shops) {
            String[] parts = line.split(" ");
            int fat = Integer.parseInt(parts[2]);
            int price = Integer.parseInt(parts[3]);

            int[] data = fatMap.get(fat);
            int minPrice = data[0];
            int count = data[1];

            if (price < minPrice) {
                data[0] = price;
                data[1] = 1;
            } else if (price == minPrice) {
                data[1] = count + 1;
            }
        }

        System.out.println(fatMap.get(15)[1] + " " + fatMap.get(20)[1] + " " + fatMap.get(25)[1]);
    }
}