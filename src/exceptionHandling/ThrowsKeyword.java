package exceptionHandling;

public class ThrowsKeyword {
    public static void main(String[] args) {
       try{
           method1();
       } catch (ArithmeticException e) {
           System.out.println(e);
       }
    }

    public static void method1() {
        method2();
    }

    public static void method2() {
        method3();
    }

    public static void method3() throws ArithmeticException {
        System.out.println(5 / 0);
    }
}

// throws Keyword
// it can be used with a function to inform the calle that, hey if you call me then my execution may lead to error so please handle it because I am not handling that
// even if we don't mention throws the error automatically bubbles up
