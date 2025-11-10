package oops.abstraction;

public class Dog extends Animal {

    public Dog() {
        super(2, "Bob");
    }
    @Override
    public void sayHello() {
        System.out.println("Bob Says Hello");
    }

    @Override
    public void eat() {
        System.out.println("Bob Eats");
    }
}
