package exceptionHandling;

public class StackTraceUsage {
    public static void main(String[] args) {
        method1(); // error will be given to JVM
    }

    public static void method1() {
        method2(); // error will be given to main
    }

    public static void method2() {
        method3(); // error will be given to method1
    }

    public static void method3() {
        System.out.println(5 / 0); // error will be given to method2
    }
}

// stackTrace: detailed info about method calls that led to exception. It's a snapshot of call-stack

// this code will also throw exception, and it will also show all execution sequence
// in this code error will propagate to JVM as no one handles it, and it will print error in console along with the stack structure