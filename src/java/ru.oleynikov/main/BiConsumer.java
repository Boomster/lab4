package main;


@FunctionalInterface
public interface BiConsumer<T,R> {
    void accept(T t, R r);
}
