package day11;

public class Box<T> {
    private T value;

    public void put(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public boolean get() {
        return false;
    }
}
