package shurmanov.list;

import java.util.LinkedList;
import java.util.List;

public class ListFilter {

    public static <T> List<T> removeDuplicates(List<T> list) {
        List<T> result = new LinkedList<>();
        if (list.isEmpty()) return result;

        T prev = null;
        for (T item : list) {
            if (!item.equals(prev)) {
                result.add(item);
                prev = item;
            }
        }
        return result;
    }

    public static void test() {
        List<Integer> numbers = List.of(1, 1, 2, 2, 3, 3, 3, 4, 4, 5);
        System.out.println("Исходный список: " + numbers);
        List<Integer> uniqueNumbers = removeDuplicates(numbers);
        System.out.println("Список без дубликатов: " + uniqueNumbers);

        List<String> strings = List.of("apple", "apple", "banana", "banana", "cherry");
        System.out.println("Исходный список: " + strings);
        List<String> uniqueStrings = removeDuplicates(strings);
        System.out.println("Список строк без дубликатов: " + uniqueStrings);
    }
}
