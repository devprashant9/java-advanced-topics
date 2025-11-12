package generics;

public class BoundedType<T extends Number> {
}

class Main5 {
    public static void main(String[] args) {
        BoundedType<Integer> boundedType1 = new BoundedType<>();
        BoundedType<Double> boundedType2 = new BoundedType<>();
    }
}



// We Can Attach a Condition on Type
// Uses "extends" For Both Parent Class & Interface
// First We Should Give Class To Be Extended

// In This Example T Can Be Any Sub-Class of Number
// Integer, Float, Double