package oops.encapsulation;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();

        // Before Encapsulation
        student1.name = "Prashant Kumar";
        // student1.age = 23; // This Gives Error As Field is Private
        student1.rollNo = 21;

        // After Encapsulation
        System.out.println(student1.getAge());
        student1.setAge(25);
        System.out.println(student1.getAge());
    }
}

// Encapsulation
// Promotes Data Hiding. Doesn't Give Direct Access to Instance Variables Directly
// Gives Us Getters and Setters to Read And Update Instance Variables
// Getter and Setter Are Convention Function. It Can Be Written in Any Way.
// Standard Way For Setter:  void set<VariableName>(T t){ this.t = t;}
// Standard Way For Getter:  T get<VariableName>(T t) { return t;}

// If We Don't Follow This Then We Need to Write The age Check Logic Each Time While Setting It
// We Have Attached That Logic With Class, So It Will Be Handled Accordingly. No One Can Manipulate It or Bypass.
// We Do This For All Instance Variables to Promote Encapsulation
