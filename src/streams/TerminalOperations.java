package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOperations {
    public static void main(String[] args) {

        // Original List
        List<Integer> numbers = Arrays.asList(1, 2, 3, 5, 8);
        System.out.println("Original List: " + numbers);

        // 1. collect
        List<Integer> collect = numbers.stream().skip(2).collect(Collectors.toList());
        System.out.println("Collected Results Are: " + collect);
        System.out.println("Same Result Without Collect in Newer Java Versions: " + numbers.stream().skip(2).toList());

        // 2. forEach
        numbers.stream().forEach(System.out::println);

        // 3. reduce
        Optional<Integer> sumResult = numbers.stream().reduce(Integer::sum);
        System.out.println("Summation of List is: " + sumResult.get());

        // 4. count
        System.out.println("Number of Items Are: " + numbers.stream().count());

        // 5. anyMatch
        System.out.println("Any Match: " + numbers.stream().anyMatch(x -> x % 2 == 0));

        // 6. allMatch
        System.out.println("All Match: " + numbers.stream().allMatch(x -> x < 5));

        // 7. noneMatch
        System.out.println("None Match: " + numbers.stream().noneMatch(x -> x > 20));

        // 8. Example: Squaring and Sorting
        Stream<Integer> result = numbers.stream().map(x -> x * x).sorted();
        System.out.println("Squared and Sorted List: " + result.toList());

        // 9. Example: Summing Values
        System.out.println("Sum of Items Are: " + numbers.stream().reduce(Integer::sum).get());

        // 10. Example: Count Occurrences of Characters
        String s = "Hello World";
        System.out.println("Occurrences of 'l' is: " + s.chars().filter(x -> x == 'l').count());

        // Stateful Operation: Current Operation is Dependent of Previous Output. Eg, reduce()
        // Stateless Operation: Current Operation is In-Dependent of Previous Output. Eg, map()

        // 11. toArray
        Object[] array = Stream.of(1, 2, 3).toArray();
        System.out.println(Arrays.toString(array));

        // 12. min
        List<Integer> numbersList = Arrays.asList(50, 20, 10, 30, 40);
        System.out.println("List is: " + numbersList);

        Optional<Integer> max = numbersList.stream().max((a, b) -> a - b);
        System.out.println("Max Value is: " + max.get());

        // 13. max
        Optional<Integer> min = numbersList.stream().max((a, b) -> b - a);
        System.out.println("Max Value is: " + min.get());
    }
}
