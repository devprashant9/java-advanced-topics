package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class MethodReference {
    public static void main(String[] args) {

        // Method Reference: use method without invoking
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

        // without method reference
        list.forEach((x) -> System.out.println(x));

        // with method reference
        list.forEach(System.out::println);
    }
}
