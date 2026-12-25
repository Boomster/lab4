package main;

import java.util.List;
import java.util.Map;

@FunctionalInterface
public interface Collector<T, K> {
    Map<K, List<T>> collect(Supplier<T> supplier, );
}
