package oops.polymorphism;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public float add(int a, float b) {
        return a + b;
    }

    public double add(double a, int b) {
        return a + b;
    }
}
