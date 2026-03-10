# Лабораторная работа по Java №5 (вариант №3)

**Автор**

*Студент: Шурманов Демид Андреевич*

*Группа: ИТ-9*

---

# Описание проекта

Данный проект реализует лабораторную работу №5, посвященную изучению **обобщенных типов (Generics)**, **коллекций (Collections)** и **потоков данных (Streams)** в языке программирования **Java**.

В рамках лабораторной работы были реализованы:

- обобщенные классы и интерфейсы
- кэширование вычислений
- обработка коллекций (List, Set, Queue, Map)
- обработка файлов и потоков данных
- функциональное программирование с использованием вариативных методов
- группирование данных

Все задания реализованы **в одном проекте**, но **в разных классах**, как требовалось в условии лабораторной работы.

Работа программы демонстрируется через **интерактивное меню** в классе `Main`.

---

# Структура проекта

```
src
└ shurmanov
├ fraction/
│ ├ Fraction.java          (Класс дроби с кэшированием)
│ ├ FractionOps.java       (Интерфейс операций над дробью)
│
├ cat/
│ ├ Cat.java               (Класс кота)
│ ├ Meowable.java          (Интерфейс мяукающих)
│ ├ Meow.java              (Класс для работы с мяуканьем)
│ └ MeowCount.java         (Счетчик мяуканий)
│
├ list/
│ └ ListFilter.java        (Удаление дубликатов из списка)
│
├ sourcream/
│ └ SourCream.java         (Анализ цен сметаны)
│
├ set/
│ ├ SetTask.java           (Поиск цифр в файле)
│ └ input.txt              (Входной файл)
│
├ queue/
│ └ QueueCheck.java        (Проверка очереди на совпадения)
│
├ stream/
│ ├ NumberCheck.java       (Обработка потока данных)
│ └ input.txt              (Входной файл)
│
└ main/
  └ Main.java              (Главный класс программы)
```

### Описание пакетов

| Пакет | Описание |
|-----|-----|
| fraction | Реализация дроби с кэшированием вещественного значения |
| cat | Работа с котами и мяуканьем (интерфейсы и счетчики) |
| list | Фильтрация списков |
| sourcream | Анализ данных о ценах с использованием Map |
| set | Поиск данных в файлах с использованием Set |
| queue | Обработка очередей |
| stream | Обработка потоков данных из файлов |
| main | Главный класс программы |

---

# Меню программы

При запуске программы пользователю предлагается выбрать задание:

```text
=== Меню ===
1 — Задание 1 (Шаблоны)
2 — Задание 2 (Количество мяуканий)
3 — Задание 3 (Список)
4 — Задание 4 (Мап)
5 — Задание 5 (Сет)
6 — Задание 6 (Очередь)
7 — Задание 7 (Стрим 1)

0 — Выход
```

*Каждый пункт меню запускает тест соответствующего задания.*

---

# Задание 1 — Шаблоны (Кэширование Дробей)

## Условие

Создать класс **Дробь**, которая имеет интерфейс с двумя методами:
- получение вещественного значения
- установка числителя и установка знаменателя

Сгенерировать такую версию дроби, которая будет **кэшировать вычисление вещественного значения**.

### Требования к классу Дробь:

- Имеет числитель: целое число
- Имеет знаменатель: целое число
- Может быть создана с указанием числителя и знаменателя
- Может вернуть строковое представление вида "числитель/знаменатель"
- Корректно обрабатывает отрицательные значения (знаменатель не может быть отрицательным)
- Переопределяет метод сравнения по состоянию

---

## Алгоритм решения

1. Создается интерфейс `FractionOps` с методами для работы с дробью
2. Создается класс `Fraction<T>`, реализующий интерфейс
3. Внутри хранится поле `cachedValue` для кэширования
4. Метод `doubleValue()` проверяет кэш перед вычислением
5. Методы `setNumerator()` и `setDenominator()` очищают кэш
6. При отрицательном знаменателе минус переносится в числитель

---

## Код

### FractionOps.java

```java
public interface FractionOps {
    double doubleValue();
    void setNumerator(int n);
    void setDenominator(int d);
}
```

### Fraction.java

```java
public class Fraction implements FractionOps {

    private int numerator;
    private int denominator;
    private Double cachedValue = null;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть 0");
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public double doubleValue() {
        if (cachedValue == null) {
            cachedValue = (double) numerator / denominator;
        }
        return cachedValue;
    }

    @Override
    public void setNumerator(int n) {
        numerator = n;
        cachedValue = null;
    }

    @Override
    public void setDenominator(int d) {
        if (d == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть 0");
        }
        if (d < 0) {
            numerator = -numerator;
            denominator = -d;
        } else {
            denominator = d;
        }
        cachedValue = null;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Fraction)) return false;
        Fraction other = (Fraction) obj;
        return numerator == other.numerator && denominator == other.denominator;
    }
}
```

### Ключевые особенности:

✅ **Кэширование** — вещественное значение вычисляется только один раз
✅ **Управление знаком** — знаменатель всегда положительный
✅ **Инвалидация кэша** — при изменении числителя или знаменателя кэш очищается
✅ **Сравнение объектов** — две дроби равны, если равны их числитель и знаменатель

---

# Задание 2 — Количество Мяуканий

## Условие

Необходимо воспользоваться классом **Кот** и методом, принимающим всех мяукающих. 

Требуется передать кота в указанный метод таким образом, чтобы после окончания его работы узнать, **сколько раз мяукал кот** за время его работы.

### Требования к классу Кот:

- Имеет Имя (строка)
- Может быть приведен к текстовой форме: "кот: Имя"
- Может помяукать с выводом: "Имя: мяу!"

### Требования к интерфейсу Мяуканье:

- Разработать метод, который принимает набор объектов, способных мяукать
- Мяукающие объекты имеют метод `public void meow()`

---

## Алгоритм решения

1. Создается класс `Cat` с именем и методом `meow()`
2. Создается интерфейс `Meowable` с методом `meow()`
3. Создается класс `MeowCount`, реализующий `Meowable`
4. `MeowCount` оборачивает кота и считает количество мяуканий
5. Класс `Meow` имеет вариативный метод `meowAll()`, принимающий массив `Meowable`

---

## Код

### Cat.java

```java
public class Cat {
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    public void meow() {
        System.out.println(name + " мяу!");
    }

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
```

### Meowable.java

```java
public interface Meowable {
    void meow();
}
```

### Meow.java

```java
public class Meow {
    public static void meowAll(Meowable... animals) {
        for (Meowable m : animals) {
            m.meow();
        }
    }
}
```

### MeowCount.java

```java
public class MeowCount implements Meowable {

    private Cat cat;
    private int count = 0;

    public MeowCount(Cat cat) {
        this.cat = cat;
    }

    @Override
    public void meow() {
        count++;
        cat.meow();
    }

    public int getCount() {
        return count;
    }

    public static void test() {
        Cat cat = new Cat("Барсик");
        MeowCount counter = new MeowCount(cat);

        Meow.meowAll(counter, counter, counter);

        System.out.println("Количество мяуканий: " + counter.getCount());
    }
}
```

### Ключевые особенности:

✅ **Паттерн Decorator** — `MeowCount` оборачивает `Cat` и добавляет подсчет
✅ **Вариативные методы** — `meowAll()` принимает переменное количество аргументов
✅ **Интерфейсы** — `Meowable` позволяет работать с любыми мяукающими объектами

---

# Задание 3 — Список (Удаление Дубликатов)

## Условие

Составить программу, которая в списке L из каждой группы подряд идущих одинаковых элементов **оставляет только один**.

---

## Алгоритм решения

1. Создается обобщенный метод `removeDuplicates<T>(List<T> list)`
2. Проходим по списку, сравнивая текущий элемент с предыдущим
3. Добавляем элемент в результат только если он отличается от предыдущего
4. Возвращаем новый список без дубликатов

---

## Код

```java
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
```

### Ключевые особенности:

✅ **Обобщенный метод** — работает с любым типом данных
✅ **Эффективность** — проходит по списку один раз (O(n))
✅ **Правильная обработка** — сравнивает смежные элементы с помощью `equals()`

---

# Задание 4 — Мап (Анализ Цен Сметаны)

## Условие

В молочных магазинах города Х продается сметана с жирностью 15, 20 и 25%.

Напишите программу, которая определяет для каждого вида сметаны, **сколько магазинов продают ее дешевле всего**.

### Формат входных данных:

Каждая строка содержит: `<Фирма> <Улица> <Жирность> <Цена>`

Пример: `Перекресток Короленко 25 120`

### Формат выходных данных:

Три числа через пробел — количество магазинов, продающих дешевле всего сметану с жирностью 15, 20 и 25%.

Пример: `12 10 0`

---

## Алгоритм решения

1. Создается Map с ключами (жирность) и значениями (минимальная цена, количество магазинов)
2. Для каждой строки входных данных:
   - Парсим жирность и цену
   - Если цена меньше минимальной → обновляем минимум и обнуляем счетчик
   - Если цена равна минимальной → увеличиваем счетчик
3. Выводим результаты для каждой жирности

---

## Код

```java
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

        System.out.println(fatMap.get(15)[1] + " " + 
                          fatMap.get(20)[1] + " " + 
                          fatMap.get(25)[1]);
    }
}
```

### Ключевые особенности:

✅ **Использование Map** — быстрый доступ по ключу (жирность)
✅ **Эффективность по памяти** — хранит только минимум и счетчик
✅ **Правильная логика** — различает "новый минимум" и "равен минимуму"

---

# Задание 5 — Сет (Поиск Цифр)

## Условие

Файл содержит текст на русском языке. Необходимо определить, **какие цифры встречаются в тексте**.

---

## Алгоритм решения

1. Открываем файл для чтения
2. Проходим по каждому символу
3. Если символ — цифра, добавляем в `TreeSet`
4. `TreeSet` автоматически сортирует элементы
5. Выводим результат

---

## Код

```java
public class SetTask {
    public static Set<Character> findDigits(String filename) throws IOException {

        Set<Character> digits = new TreeSet<>();

        BufferedReader reader = new BufferedReader(new FileReader(filename));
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
```

### Ключевые особенности:

✅ **TreeSet** — автоматически удаляет дубликаты и сортирует
✅ **Работа с файлами** — используется `BufferedReader` для эффективного чтения
✅ **Обработка исключений** — правильно обрабатываются ошибки ввода-вывода

---

# Задание 6 — Очередь (Проверка на Совпадения)

## Условие

Определить, есть ли в очереди L хотя бы один элемент, который равен следующему за ним элементу **по кругу** (первый элемент считается следующим для последнего).

---

## Алгоритм решения

1. Если очередь пуста, возвращаем false
2. Преобразуем очередь в список
3. Проходим по каждому элементу, сравнивая его со следующим
4. Используем операцию модуля `%` для кругового перехода
5. Если найдено совпадение, возвращаем true

---

## Код

```java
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

        System.out.println("Очередь q1: " + q1 + " → есть совпадение? " + 
                          hasAdjacentEqual(q1));
        System.out.println("Очередь q2: " + q2 + " → есть совпадение? " + 
                          hasAdjacentEqual(q2));
        System.out.println("Очередь q3: " + q3 + " → есть совпадение? " + 
                          hasAdjacentEqual(q3));
        System.out.println("Очередь q4: " + q4 + " → есть совпадение? " + 
                          hasAdjacentEqual(q4));
    }
}
```

### Ключевые особенности:

✅ **Обобщенный метод** — работает с очередями любого типа
✅ **Круговая логика** — корректно обрабатывает переход от последнего элемента к первому
✅ **Эффективность** — один проход по очереди (O(n))

---

# Задание 7 — Стрим (Обработка Потока Данных)

## Условие

Дан текстовый файл со строками, содержащими имя человека и его номер в форме: `Имя:Номер`

Пример входных данных:
```
Вася:5
Петя:3
Аня:5
```

Необходимо:
1. Прочитать всех людей из файла
2. Привести все имена к нижнему регистру с первой заглавной буквой
3. Убрать из перечня всех людей без номеров
4. Сгруппировать имена оставшихся людей по их номеру

Ожидаемый результат: `{5:[Вася, Аня], 3:[Петя]}`

---

## Алгоритм решения

1. Используем `Files.lines()` для чтения файла потоком
2. Фильтруем строки, содержащие `":"` и не заканчивающиеся на `":"`
3. Разбиваем каждую строку на имя и номер
4. Приводим имя к правильному формату (capitalize)
5. Конвертируем номер в Integer
6. Используем `Collectors.groupingBy()` для группирования по номеру

---

## Код

```java
public class NumberCheck {

    public static void test() {
        String filename = "src/shurmanov/stream/input.txt";

        try (Stream<String> lines = Files.lines(Paths.get(filename))) {

            Map<Integer, List<String>> grouped = lines
                    // Оставляем только строки с номером
                    .filter(s -> s.contains(":") && !s.endsWith(":"))
                    // Разбиваем строку на [имя, номер]
                    .map(s -> s.split(":"))
                    // Приводим к паре (имя, номер)
                    .map(arr -> new AbstractMap.SimpleEntry<>(
                            capitalize(arr[0].trim()),               // имя
                            Integer.parseInt(arr[1].trim())          // номер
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
```

### Ключевые особенности:

✅ **Stream API** — декларативный стиль обработки данных
✅ **Цепочка преобразований** — filter → map → collect
✅ **Collectors** — использование `groupingBy()` и `mapping()`
✅ **Try-with-resources** — автоматическое закрытие ресурсов

---

# Технологии и библиотеки

- **Java 11+** — использование современных возможностей языка
- **Collections Framework** — List, Set, Queue, Map
- **Stream API** — функциональная обработка данных
- **Generics** — обобщенные типы и методы
- **File I/O** — работа с файлами

---

# Итог

В ходе лабораторной работы были изучены:

- ✅ Обобщенные типы (Generics)
- ✅ Кэширование вычислений
- ✅ Коллекции (List, Set, Queue, Map)
- ✅ Функциональные интерфейсы
- ✅ Вариативные методы
- ✅ Потоки данных (Streams)
- ✅ Работа с файлами
- ✅ Группирование и фильтрация данных

**Данный проект демонстрирует использование универсальных алгоритмов, которые могут работать с различными типами данных, и применение функционального подхода к обработке коллекций.**

---

