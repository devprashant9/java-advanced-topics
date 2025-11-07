package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamThird {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90);
        System.out.println(list.stream().skip(2).limit(3).toList());

        Optional<Integer> reduce = list.stream().reduce(Integer::sum);
        System.out.println(reduce.get());

        // anyMatch
        // allMatch
        // noneMatch
        // findFirst
        // findAny

        // Example
        List<String> names = Arrays.asList("Anna", "Bob", "Charlie", "David");
        System.out.println(names.stream().filter(x -> x.length() > 3).toList());

        // Example
        List<Integer> list1 = Arrays.asList(5, 2, 9, 1, 6);
        System.out.println(list1.stream().map(x -> x * x).sorted().toList());

        // Example
        List<Integer> list2 = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(list2.stream().reduce(Integer::sum).get());

        // Example
        String s = "Hello World";
        IntStream chars = s.chars();
        System.out.println( chars.filter(x -> x == 'l').count());
    }
}
