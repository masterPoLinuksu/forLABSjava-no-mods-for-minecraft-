package lab5.zad2;

import java.util.Random;

public class Funs {
    public static void meowsCare(Meowable... objects) {
        Random random = new Random();

        for (Meowable object : objects) {
            int times = random.nextInt(10) + 1;

            for (int i = 0; i < times; i++) {
                object.meow();
            }
        }
    }
}