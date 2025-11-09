package classesAndObjects.constructors;

public class ConstructorExample {
    public static void main(String[] args) {
        Table table = new Table(4);
    }
}

class Table {
    int numberOfLeg;

    public Table(int numberOfLeg) {
        this.numberOfLeg = numberOfLeg;
    }

}

// Constructor
// Used to Initialize Data Members
// By Default JVM Creates a Constructor And Assigns Default Values If Not Specifically Called During Compile Time.
// Constructor Can Be Overloaded
// It Has Same Name As Class Name And Doesn't Return a Value
// It Can Have Access Modifiers
// We Can Call Parent Class Constructor Using super() Keyword And Should Be First Line of Child Constructor
// A Constructor Can Be Default or Parameterized
// Called Automatically When an Object is Created
// Constructor Can Be Chained Within a Class Using this()
// A Class Can Have Multiple Constructors
