package exceptionHandling;

public class TryCatchBlock {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40};
        int[] divide = {3, 1, 0, 2};

        // ArithmeticException extends RunTimeException extends Exception extends Throwable implements Serializable

        // Handing Arithmetic Exception Using Arithmetic Class
        System.out.println("Using Main Class Reference");
        for (int i = 0; i < 4; i++) {
            try {
                System.out.println(divideNumber(numbers[i], divide[i]));
            } catch (ArithmeticException e) {
                System.out.println(e);
            }
        }

        // Handing Arithmetic Exception But Giving Parent Class Reference
        System.out.println("Using Parent Class Reference");
        for (int i = 0; i < 4; i++) {
            try {
                System.out.println(divideNumber(numbers[i], divide[i]));
            } catch (Exception e) {
                System.out.println(e);
            }
        }

        // Handing Arithmetic Exception But At Different Hierarchy
        System.out.println("Different Hierarchy But Redundant Usage: ");
//        for (int i = 0; i < 4; i++) {
//            try {
//                System.out.println(divideNumber(numbers[i], divide[i]));
//            } catch (Exception e) { // exception will be caught here only
//                System.out.println(e);
//            } catch (RuntimeException e) { // redundant usage as it will caught in parent class
//                System.out.println(e);
//            } catch (ArithmeticException e) { // redundant usage as it will caught in parent class
//                System.out.println(e);
//            }
//        }

        // Handing Arithmetic Exception But At Different Hierarchy
        System.out.println("Different Hierarchy Correct Usage");
        for (int i = 0; i < 4; i++) {
            try {
                System.out.println(divideNumber(numbers[i], divide[i]));
            } catch (ArithmeticException e) { // try to handle here
                System.out.println(e);
            } catch (RuntimeException e) { // if child fails it will be handled here
                System.out.println(e);
            } catch (Exception e) {  // or else it will be handled here
                System.out.println(e); // this is also redundant because if we know that exception can be of multiple type then directly give reference of the Parent class that can handle it all at once
            }
        }
    }

    public static int divideNumber(int numerator, int denominator) {
        return numerator / denominator;
    }
}