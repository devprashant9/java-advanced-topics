package streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOperations {
    public static void main(String[] args) {

        // Original List
        List<String> names = Arrays.asList("Akshit", "Ram", "Shyam", "Ghanshyam", "Akshit", "Akash");
        System.out.println("Original List: " + names);

        // 1. filter
        Stream<String> filteredNames = names.stream().filter(x -> x.startsWith("A"));
        System.out.println("Filtered Results Are: " + filteredNames.toList());

        // 2. map
        Stream<String> changedNames = names.stream().map(String::toUpperCase);
        System.out.println("Names in UpperCase Are: " + changedNames.toList());

        // 3. sorted
        Stream<String> sortedNames = names.stream().sorted((o1, o2) -> o1.length() - o2.length());
        System.out.println("Sorted Names On Length Are: " + sortedNames.toList());

        // 4. distinct
        Stream<String> distinctNames = names.stream().distinct();
        System.out.println("Unique Names Are: " + distinctNames.toList());

        // 5. skip
        Stream<String> skippedNames = names.stream().skip(2);
        System.out.println("Results After Skipping 2 Names: " + skippedNames.toList());

        // 6. limit
        Stream<String> limitResults = names.stream().limit(3);
        System.out.println("First Three Results Are: " + limitResults.toList());

        // 7. peek
        // works like forEach but intermediate operation
        Stream<String> peek = names.stream().peek(System.out::println);
        System.out.println("Results After Peeking: " +peek.toList());

        // 8. flatMap
        // flattens list os lists
        List<List<Integer>> listOfList = List.of(List.of(10, 20, 30), List.of(40, 50, 60));
        System.out.println("List of Lists is: " +listOfList);

        List<Integer> newList = listOfList.stream().flatMap(Collection::stream).map(x -> x + 5).toList();
        System.out.println("Flattened List With 5 Added is: " +newList);

        // 9. flatMap + split
        List<String> sentences = Arrays.asList("Hello World", "Java Streams Are Powerful", "flatMap() is Useful");
        Stream<String> stringStream = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")));
        System.out.println("Flattened Result is: " +stringStream.toList());
    }
}
