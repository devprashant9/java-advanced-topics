package oops.polymorphism;

public class Animal {
    protected String name;

    protected void sayHello() {
        System.out.println("Hello From Animal Class");
    }

}

class Cat extends Animal {

    @Override
    protected void sayHello() {
        System.out.println("Hello From Cat Class");
    }

    protected void sayMeow() {
        System.out.println("Cat Says Meow");
    }
}


