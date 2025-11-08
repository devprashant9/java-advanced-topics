package exceptionHandling;

public class ThrowKeyword {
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
       try{
           System.out.println(5 / 0);
       } catch (Exception e){
           throw new ArithmeticException("Dividing by Zero"); // used to explicitly throw error to calle
       }
    }
}

// throw: used to manually throw a error back to calle