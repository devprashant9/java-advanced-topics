package streams;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsUsages {
    public static void main(String[] args) {
        List<String> listNames = Arrays.asList("Alice", "Bob", "Charlie");
        System.out.println("Strings List: " + listNames);

        List<Integer> listNumbers = Arrays.asList(10, 30, 20, 10, 40, 50);
        System.out.println("Numbers List: " + listNumbers);

        // 1. Collecting to List
        System.out.println("Starts With A: " + listNames.stream().filter(x -> x.startsWith("A")).collect(Collectors.toList()));

        // 2. Collecting to Set
        System.out.println("Unique Elements: " + listNumbers.stream().collect(Collectors.toSet()));

        // 3. Collecting to Specific Collection
        System.out.println("Converting to Specific Collection" + listNames.stream().collect(Collectors.toCollection(() -> new ArrayDeque<>())));

        // 4. Joining Strings
        System.out.println("Joining Strings: " + listNames.stream().collect(Collectors.joining(", ")));

        // 5. Summarizing Data
        IntSummaryStatistics stats = listNumbers.stream().collect(Collectors.summarizingInt(x -> x));
        System.out.println("Statistics of Data is: ");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Min: " + stats.getMin());
        System.out.println("Max: " + stats.getMax());

        // 6. Directly Picking Stats
        System.out.println("Getting Specific Stats: " + listNumbers.stream().collect(Collectors.averagingInt(x -> x)));

        // 7. Grouping Elements
        List<String> words = Arrays.asList("hello", "world", "java", "streams", "collecting");
        System.out.println("Before Grouping: " + words);
        Map<Integer, List<String>> groupedItems = words.stream().collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped Elements Are: ");
        System.out.println(groupedItems);

        // 8. Example: Collecting Names By Length
        List<String> l1 = Arrays.asList("Anna", "Bob", "Charlie", "Brian", "Alice");
        System.out.println("Answer 1: " + l1.stream().collect(Collectors.groupingBy(String::length)));

        // 9. Example: Counting Word Occurrences
        String sentence = "hello world hello java world";
        System.out.println("Answer 2: " + Arrays.stream(sentence.split(" ")).collect(Collectors.groupingBy(x -> x, Collectors.counting())));
    }
}
