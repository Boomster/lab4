package main;

import java.util.*;

public class CollectionManager {
    public static <T, R> List<R> MyFunction(List<T> list, Converter<? super T,? extends R> applier) {
        List<R> resList = new ArrayList<>();
        for(T t : list){
            resList.add(applier.convert(t));
        }
        return resList;
    }

    public static <T> List<T> MyFilter(List<T> list, Converter<? super T, Boolean> applier){
        List<T> resList = new ArrayList<>();
        for(T t : list){
            if (applier.convert(t)) resList.add(t);
        }
        return resList;
    }

    public static <T> T MyReducer(List<T> list, T identity, Accumulator<T> applier){
        if (list == null || list.isEmpty()) {
            return identity;
        }
        T resVal = identity;
        for(T t : list){
            resVal = applier.reduce(resVal, t);
        }
        return resVal;
    }

    public static <T, P>  P MyCollector(List<T> items, Supplier<P> collectionFactory , BiConsumer<P,T> accumulator) {
        P result = collectionFactory.get();
        for (T item : items) {
            accumulator.accept(result, item);
        }
        return result;
    }


}
