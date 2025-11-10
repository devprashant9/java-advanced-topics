package interfaces;

public interface Animal {

    public static final int MAX_AGE = 10;

    public abstract void eat();
    void sleep();

    public static void info() {
        System.out.println("Static Method of Animal Interface");
    } // Part of Interface

    default void run() {
        System.out.println("Animal Interface is Running");
    } // Part of Instances
}
