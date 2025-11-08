package streams;

import java.util.List;
import java.util.stream.Stream;

public class ParallelStream {
    public static void main(String[] args) {
        // enables ||el processing of elements
        // multiple threads can process parts of stream simultaneously
        // improved performance for large data sets

        System.out.println("Sequential Stream Time");
        long startTime = System.currentTimeMillis();
        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(20000).toList();

        List<Long> factorialList = list.stream().map(ParallelStream::factorial).toList();
        long endTime = System.currentTimeMillis();
        System.out.println("Total Time Taken: " + (endTime - startTime));

        System.out.println("Parallel Stream Time");
        startTime = System.currentTimeMillis();
        list = Stream.iterate(1, x -> x + 1).limit(20000).toList();

        factorialList = list.parallelStream().map(ParallelStream::factorial).toList();
        endTime = System.currentTimeMillis();
        System.out.println("Total Time Taken: " + (endTime - startTime));

        // Parallel Stream: Works Best With Large Data Set. Tasks Should Be Independent
        // Parallel Stream to Stream: Stream<T> = parallelStream().sequential()
    }

    public static long factorial(int n) {
        long res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
        }
        return res;
    }
}
