package shurmanov.fraction;

public class Fraction implements FractionOps {

    private int numerator;
    private int denominator;

    // кэш вещественного значения
    private Double cachedValue = null;

    public Fraction(int numerator, int denominator) {

        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть 0");
        }

        // если знаменатель отрицательный — переносим минус в числитель
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }

        this.numerator = numerator;
        this.denominator = denominator;
    }

    // получение вещественного значения (с кэшированием)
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

        return numerator == other.numerator &&
                denominator == other.denominator;
    }

//    @Override
//    public int hashCode() {
//        return 31 * numerator + denominator;
//    }

    public static void test() {

        Fraction f = new Fraction(1, 2);

        System.out.println("Дробь: " + f);
        System.out.println("Вещественное значение: " + f.doubleValue());

        f.setNumerator(3);
        System.out.println("\nПосле изменения числителя:");
        System.out.println("Дробь: " + f);
        System.out.println("Вещественное значение: " + f.doubleValue());

        f.setDenominator(4);
        System.out.println("\nПосле изменения знаменателя:");
        System.out.println("Дробь: " + f);
        System.out.println("Вещественное значение: " + f.doubleValue());

        Fraction f2 = new Fraction(3,4);

        System.out.println("\nСравнение дробей:");
        System.out.println("f equals f2 -> " + f.equals(f2));
    }
}