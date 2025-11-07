package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamFirst {
    public static void main(String[] args) {
        // stream => intermediate operations => terminal operations

        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

        // 1. creating stream from collections
        System.out.println(list.stream().filter(x ->  x % 2 == 0).count());

        Stream<Integer> integerStream = list.stream().map(x -> x + 50); // map returns stream
        System.out.println(integerStream.toList());

        // 2. creating stream from array
        String[] array = {"Apple", "Mango", "Cherry"};
        Stream<String> stream = Arrays.stream(array);

        // 3. creating stream using Stream interface
        Stream<Integer> integerStream1 = Stream.of(10, 20, 30);

        // 4. creating infinite stream using Stream interface
        Stream<Integer> limit = Stream.generate(() -> 1).limit(10);
        System.out.println(limit.toList());

        // 5. creating infinite stream using Stream interface
        Stream<Integer> iterate = Stream.iterate(1, (x) -> x + 1).limit(10);
        System.out.println(iterate.toList());
    }
}
