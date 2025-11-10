package interfaces;

public class Dog implements Animal{
    @Override
    public void eat() {
        System.out.println("Dog Eats");
    }

    @Override
    public void sleep() {
        System.out.println("Dog Sleeps");
    }
}
