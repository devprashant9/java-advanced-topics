package streams;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class FunctionUsage {
    public static void main(String[] args) {

        // Function<T, R>: accepts an argument and returns a result
        // method: R apply(T t);

        Function<Integer, Integer> squared = ((x) -> x * x);
        System.out.println("Square of Number is: " + squared.apply(10));

        // default method
        System.out.println("Double Squared of Number is: " + squared.andThen(squared).apply(10));

        // static method
        Function<Integer, Integer> identity = Function.identity();
        System.out.println("Example of Identity: " + identity.apply(10));

        // Operates on 2 arguments and returns a result
        BiFunction<Integer, Integer, Boolean> biFunction = ((x, y) -> x > y);
        System.out.println("Example of BiFunction: " + biFunction.apply(50, 60));

        // when input and output are same
        // extends Function<T>
        UnaryOperator<Integer> sum = (x -> x + 10);
        System.out.println("Example of UnaryOperator: " + sum.apply(20));

        // when input and output are same
        // extends BiFunction<T, T, T>
        BinaryOperator<Integer> sub = ((x, y) -> x - y);
        System.out.println("Example of binaryOperator: " + sub.apply(10, 20));
    }
}
