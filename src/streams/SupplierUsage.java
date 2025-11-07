package streams;

import java.util.function.Supplier;

public class SupplierUsage {
    public static void main(String[] args) {

        // Supplier<T>: returns a result
        // method: T get();

        Supplier<Integer> supplier = (() -> 20);
        System.out.println(supplier.get());

        // a method can return only one value thus NO BiSupplier
    }
}
