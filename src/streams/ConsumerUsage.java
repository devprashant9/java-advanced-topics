package streams;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ConsumerUsage {
    public static void main(String[] args) {

        // ConsumerUsage<T>: takes an argument and returns nothing
        // method: void accept(T t):

        Consumer<Integer> consumer = ((x) -> {
            System.out.println(x);
        });
        consumer.accept(100);

        // Operates on 2 arguments
        BiConsumer<Integer, Integer> biConsumer = ((x, y) -> {
            System.out.println(x + y);
        });
        biConsumer.accept(20, 30);
    }
}
