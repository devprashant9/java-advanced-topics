package streams;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class PredicateUsage {
    public static void main(String[] args) {

        // Predicate<T>: boolean valued function
        // method: test(T t);

        Predicate<Integer> predicate = ((x) -> {
            return x % 2 == 0;
        });
        System.out.println(predicate.test(10));

        // Operates on 2 arguments
        BiPredicate<Integer, Integer> biPredicate = ((x, y) -> x > y);
        System.out.println(biPredicate.test(20, 30));
    }
}
