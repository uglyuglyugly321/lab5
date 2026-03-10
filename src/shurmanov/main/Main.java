package shurmanov.main;
import shurmanov.fraction.Fraction;
import shurmanov.cat.*;
import shurmanov.list.ListFilter;
import java.util.Scanner;

import shurmanov.queue.QueueCheck;
import shurmanov.set.SetTask;
import shurmanov.sourcream.SourCream;
import shurmanov.stream.NumberCheck;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=== Меню ===");
            System.out.println("1 — Задание 1 (Шаблоны)");
            System.out.println("2 — Задание 2 (Количество мяуканий)");
            System.out.println("3 — Задание 3 (Список)");
            System.out.println("4 — Задание 4 (Мап)");
            System.out.println("5 — Задание 5 (Сет)");
            System.out.println("6 — Задание 6 (Очередь)");
            System.out.println("7 — Задание 7 (Стрим 1)");

            System.out.println("0 — Выход");
            System.out.print("Выберите пункт: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> Fraction.test();
                case 2 -> MeowCount.test();
                case 3 -> ListFilter.test();
                case 4 -> SourCream.test();
                case 5 -> SetTask.test();
                case 6 -> QueueCheck.test();
                case 7 -> NumberCheck.test();
                case 0 -> System.out.println("Выход...");
                default -> System.out.println("Неверный ввод!");
            }

        } while (choice != 0);
    }
}