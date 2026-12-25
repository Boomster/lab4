package box;

public class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public Box(){
        this.value = null;
    }

    public T getValue() {
        T returnvalue = this.value;
        value = null;
        return returnvalue;
    }

    public void setValue(T value) throws RuntimeException {
        if (this.value == null)
        this.value = value;
        else throw new RuntimeException("Box is already full!");
    }

    public boolean isFull() {
        return this.value != null;
    }

    @Override
    public String toString() {
        return "Box{" +
                "value=" + value +
                '}';
    }
}
