package oops.polymorphism;

public class Test {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(10, 10)); // Matches Signature And Calls Appropriate Function
        System.out.println(calculator.add(10, 20.5f)); // Matches Signature And Calls Appropriate Function

        Animal animal = new Animal();
        animal.sayHello();

        Cat cat = new Cat();
        cat.sayHello();

        // We Can Also Do This
        Animal cat1 = new Cat();
        cat1.sayHello();
         // cat1.saMeow(); // Not Allowed As Reference is Of Animal
    }
}

// Polymorphism

// Function Overloading: Compile Time Polymorphism
// Same Function Names But Different Parameter List Somehow. Difference in Number of Parameters of Data Types

// Function Overriding: Run Time Polymorphism
// Function Signature of Parent Class is Changed By Child Class At Run Time
// Works in Case of Inheritance

// Up Casting
// Down Casting