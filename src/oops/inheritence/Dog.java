package oops.inheritence;

public class Dog extends Animal {

    @Override
    public void sayHello() { // Overriding
        System.out.println("Woof");
    }

    public void eatFood() {
        System.out.println("Pedigree");
    }
}
