package exceptionHandling;

public class HandlingException {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40};
        int[] divide = {3, 1, 0, 2};

        // this will not print 40/2, as it will skip the block on error
        System.out.println("For Inside Try-Catch");
        try {
            for (int i = 0; i < 4; i++) {
                System.out.println(divideNumber(numbers[i], divide[i]));
            }
        } catch (ArithmeticException e) {
            System.out.println(e);
        }

        // this will work for 40/2, as each iteration is contained inside a try-catch block
        System.out.println("Each Iteration Inside Try-Catch");
        for (int i = 0; i < 4; i++) {
            try {
                System.out.println(divideNumber(numbers[i], divide[i]));
            } catch (ArithmeticException e) {
                System.out.println(e);
            }
        }
    }


    public static int divideNumber(int numerator, int denominator) {
        return numerator / denominator;
    }
}

// if an exception is thrown JVM exists the current block and goes to the next nearest block
// usually when we print object we get hashcode with class name, but it does not happen here with exception object
// this is because println() invokes the toString() method which has been overridden by Throwable class

// we can have multiple try-catch blocks, and they can be nested within themselves
// one try block can have multiple catch blocks as well
