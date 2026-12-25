package main;

@FunctionalInterface
public interface Accumulator<T> {
    T reduce(T accumulant, T element);
}
