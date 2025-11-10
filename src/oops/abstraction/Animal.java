package oops.abstraction;

public abstract class Animal {

    private int age;
    private String name;

    protected Animal(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void sayHello();

    public void sleep() {
        System.out.println("Sleep");
    }

    public abstract void eat();
}
