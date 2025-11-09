package classesAndObjects.topLevelClass;

import java.util.Arrays;

public class HelloWorld {
    // main method must be public & static
    // so that JVM can access it and doesn't require to instantiate it in order to run
    // main is the function name which helps JVM to understand the entry point of the code
    // args is for command line arguments if we are passing any
    // JVM looks for the exact same signature for main() method
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println(Arrays.toString(args)); // array used for command line arguments

        // Command Line Arguments: java HelloWorld.java first second third
        // args = [first, second, third]
    }
}
