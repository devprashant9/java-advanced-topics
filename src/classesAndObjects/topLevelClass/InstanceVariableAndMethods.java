package classesAndObjects.topLevelClass;

public class InstanceVariableAndMethods {

    public static void main(String[] args) {

        // Instance: Creating Object of a Class Using new Keyword And Happens Dynamic Allocation
        // Memory Space is Allocated in Heap
        // Each Object is Allocated Separate Memory Space

        // 1. This Object Has Separate Copy of Class Person
        Person p1 = new Person("Prashant Kumar", 25);
        p1.printName(); // accessing methods using . operator
        System.out.println(p1.name); // accessing members using . operator
        System.out.println(p1.age);

        // 2. This Object Has Separate Copy of Class Person
        Person p2 = new Person("Prashant Kumar", 25);
        p2.printName();
        System.out.println(p2.name);
        System.out.println(p2.age);

        // Printing Objects
        System.out.println("Printing Object1: " + p1); // runs toString()
        System.out.println("Printing Object1: " + p2); // runs toString()

        // Verifying Objects
        System.out.println("Using ==: " + (p1 == p2)); // Compares Reference in Heap
        System.out.println("Using equals(): " + p1.equals(p2)); // Compares Using toString() Method

        // The == Compares Object Memory Address in Heap And Different Objects Are Given Different Memory Address
        // The equals() Compares Object Using
    }
}

// Person Class
class Person {
    // Instance Variables: Variables Within The Class
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Instance Methods: Methods Within The Class
    public void printName() {
        System.out.println("Name is: " + this.name);
    }
}

// Class vs Objects
// Class is a Blueprint of an Object. It Contains Common Variables And Methods. Its Logical View
// Object is an Instance of Class. It's Physical And Exists in Heap.