package util;

public class IdGenerator {

    private static int counter = 0;

    public static String nextId() {
        return "n" + (++counter);
    }

    public static void reset() {
        counter = 0;
    }
}