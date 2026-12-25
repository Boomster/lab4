package storage;

import java.util.Optional;

public class Storage<T> {
    private final T value;

    public Storage(T value) {
        this.value = value;
    }

    public Optional<T> getValue() {
        try {
            return Optional.of(this.value);
        } catch  (NullPointerException e) {
            return Optional.empty();
        }
    }

    @Override
    public String toString() {
        return "Storage{" +
                "value=" + value +
                '}';
    }
}
