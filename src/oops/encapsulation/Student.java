package oops.encapsulation;

public class Student {
    String name;
    int rollNo;
    // int age; // Before Encapsulation

    private int age; // Restrict Variable From Accessing

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if(age < 0) {
            age = 0;
        }
        this.age = age;
    }
}
