package streams;

public class LambdaExpression {
    public static void main(String[] args) {

        /*
         *Lambda Functions
         *   no access modifier, no return type, no name
         *   () -> {}
         *   used to implement functional interfaces
         *Functional Interface
         *  only 1 abstract method but can have multiple static and default methods
         */

        // Method 1: Implementation of Interface Using Anonymous Class
        Math sum = new Math() {
            @Override
            public int operate(int a, int b) {
                return (a + b);
            }
        };  // it will create object on the fly
        System.out.println(sum.operate(10, 20));

        // Using the Implementation Class
        Sum sum2 = new Sum();
        System.out.println(sum2.operate(10, 60));


        // With Lambda Functions
        Math sub = ((int a, int b) -> a - b);
        System.out.println(sub.operate(20, 10));
    }
}


// Method 2: Implementation of Interface Using Separate Class
class Sum implements Math {

    @Override
    public int operate(int a, int b) {
        return (a + b);
    }
}


// Example of Functional Interface
@FunctionalInterface
interface Math {
    int operate(int a, int b);
}

