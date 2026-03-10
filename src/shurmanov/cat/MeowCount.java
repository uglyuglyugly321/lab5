package shurmanov.cat;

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
