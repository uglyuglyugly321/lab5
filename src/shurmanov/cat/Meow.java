package shurmanov.cat;

public class Meow {

    public static void meowAll(Meowable... animals) {

        for (Meowable m : animals) {
            m.meow();
        }

    }

}