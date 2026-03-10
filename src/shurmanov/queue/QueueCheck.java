package shurmanov.queue;

import java.util.*;

public class QueueCheck {

    public static <T> boolean hasAdjacentEqual(Queue<T> queue) {
        if (queue.isEmpty()) return false;

        List<T> list = new ArrayList<>(queue);
        int n = list.size();

        for (int i = 0; i < n; i++) {
            T current = list.get(i);
            T next = list.get((i + 1) % n); // круговой переход
            if (current.equals(next)) {
                return true;
            }
        }
        return false;
    }

    public static void test() {
        Queue<Integer> q1 = new LinkedList<>(Arrays.asList(1, 2, 3, 1));
        Queue<Integer> q2 = new LinkedList<>(Arrays.asList(1, 2, 2, 3));
        Queue<Integer> q3 = new LinkedList<>(Arrays.asList(1, 2, 3, 4));
        Queue<Integer> q4 = new LinkedList<>(Arrays.asList());

        System.out.println("Очередь q1: " + q1 + " → есть совпадение? " + hasAdjacentEqual(q1));
        System.out.println("Очередь q2: " + q2 + " → есть совпадение? " + hasAdjacentEqual(q2));
        System.out.println("Очередь q3 : " + q3 + " → есть совпадение? " + hasAdjacentEqual(q3));
        System.out.println("Очередь q4: " + q4 + " → есть совпадение? " + hasAdjacentEqual(q4));
    }


}