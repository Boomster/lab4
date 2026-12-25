package main;

@FunctionalInterface
public interface Converter<T,R>{
    R convert(T source); 
}
