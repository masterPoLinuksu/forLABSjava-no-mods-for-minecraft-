package lab5.zad2;

public class MeowCounter implements Meowable {
    private final Meowable original;
    private int count;

    public MeowCounter(Meowable original) {
        this.original = original;
    }
    @Override
    public void meow() {
        original.meow();
        count++;
    }
    public int getCount() {
        return count;
    }
    @Override
    public String toString() {
        return original.toString();
    }
}
