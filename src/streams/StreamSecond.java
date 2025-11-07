package streams;

import java.util.Arrays;
import java.util.List;

public class StreamSecond {
    public static void main(String[] args) {
        // intermediate operations returns a Stream, so convert it to list

        List<String> list = Arrays.asList("Akash", "Amit", "Anurag", "Ayush", "Avikash");

        List<String> answerList = list.stream()
                .filter((x) -> x.startsWith("A"))
                .filter((x) -> x.endsWith("h"))
                .toList();
        System.out.println(answerList);

        List<Integer> list2 = Arrays.asList(10, 20, 30, 40, 50);
        List<Integer> squaredAnswer = list2.stream().map((x) -> x * x).toList();
        System.out.println(squaredAnswer);

        // sorted
        // distinct
        // limit
        // skip
        // count
    }
}
