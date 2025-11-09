package classesAndObjects.codeBlocks;

public class CodeBlocks {
    public static void main(String[] args) {
        int age = 10;
        if(age > 7) { // code block start
            System.out.println("Age is Greater");
        } // code block end

        Computer comp1 = new Computer(4);
        Computer comp2 = new Computer(4);
    }
}

class Computer {

    int core;

    public Computer(int core) {
        this.core = core;
    }

    // block inside class is a static block
    // loads when execution starts
    // run only once
    static {
        System.out.println("Hello World");
    }

    // runs on every object creation of class before constructor invocation
    {
        System.out.println("Before Constructor");
    }
}
