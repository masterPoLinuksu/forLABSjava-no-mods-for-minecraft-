package lab4;

public class Box<T> {
    private T value;

    public Box() {

    }
    public void put(T value) {
        if (isFilled()) {
            throw new IllegalArgumentException("Коробка уже заполнена");
        }
        this.value = value;
    }
    public boolean isFilled() {
        return value != null;
    }
    public T take() {
        T result = value;
        value = null;
        return result;
    }
    @Override
    public String toString() {
        return "Коробка: " + value;
    }
}
