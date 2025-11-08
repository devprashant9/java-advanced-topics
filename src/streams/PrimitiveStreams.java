package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PrimitiveStreams {
    public static void main(String[] args) {
        int[] numbersPrimitive = {1, 2, 3, 4, 5};
        Integer[] numbersObject = {1, 2, 3, 4, 5};

        IntStream primitiveStream = Arrays.stream(numbersPrimitive);
        Stream<Integer> objectStream = Arrays.stream(numbersObject);

        List<Integer> list = primitiveStream.map(x -> x + 5).boxed().toList();
        System.out.println("Answer List is: " + list);

        DoubleStream doubleStream = new Random().doubles(5);
        System.out.println("Random Numbers Using Stream: " + doubleStream.boxed().toList());
    }
}
