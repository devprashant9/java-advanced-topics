package exceptionHandling;

public class CreatingException {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40};
        int[] divide = {3, 1, 0, 2};

        for (int i = 0; i < 4; i++) {
            System.out.println(divideNumber(numbers[i], divide[i]));
        }

    }

    public static int divideNumber(int numerator, int denominator) {
        return numerator / denominator;
    }
}

// the current code throws exception when we try numbers[2]/divide[2], because we are trying to divide by zero
// however numbers[3]/divide[3] is correct, but the compiler gave an error and stopped the program
// ideally this should not happen

// if some part of code is giving us runtime error then it should not disrupt the normal flow of the program
// this thing is handled using Exception-handling


// throws: makes caller aware that current function can cause an exception please handle that
// throw: handles the exception still passes the exception to the caller

// finally: runs no matter exception occurred or not