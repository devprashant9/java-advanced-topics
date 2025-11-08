package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LazyEvaluation {
    public static void main(String[] args) {
        // Stateful Operations: sorted(), distinct()
        // Stateless Operations: map()

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

        Stream<String> stringStream = names.stream()
                .filter(name -> {
                    System.out.println("Filtering: " + name);
                    return name.length() > 3;
                });
        System.out.println("Before Terminal Operation");

        List<String> result = stringStream.toList();

        System.out.println("After Terminal Operation");
        System.out.println(result);
    }
}
