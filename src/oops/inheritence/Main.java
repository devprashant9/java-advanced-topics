package oops.inheritence;

public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.setAge(2);
        dog.setName("Bob");
        dog.sayHello();

    }
}

// Inheritance
// Two Class Animal and Dog Can Have Common Properties Like "name" and "age"
// If We Write This As Instance Variable Then We Are Repeating Ourselves And Not Following DRY (Don't Repeat Yourself)
// And Also In Future There Can Be More Such Animals With "name" and "age" As a Field

// Inheritance Helps to Prevent This
// Common Properties and Methods Are Kept in Parent Class
// Child Class "extends" Parent Class And Can Use All Properties And Methods
// If Parent Class Has Constructor Child Class Needs to Call It Via Super() Keyword If Its an Arg Constructor
// No Arg Constructor Automatically Gets Called Via JVM Without Explicit Writing
// It Should Always Be Called First So That Parent Object Instantiate Completely Before Put Into Use
// Object Of Child Class Can Be Made By Using Parent Class Reference
// Properties and Methods That Needs To Be Kept Private But Can Be Also Accessed From Other Packages Needs To Be Marked As Protected as Private Won't Allow Access
// A Child Class Can Extend Only One Parent Class
// During Object Creation, Always Top Level Parent Gets Called, Then Lower Level
// We Can Use Super.<Parent Method Name> to Call Method of Immediate Parent Class And Can Be Used Anywhere

// Types of Inheritance
// Single Level: Parent -> Child
// Multi-Level: Parent -> Child1 -> Child2
// Hierarchical: Parent1 -> Child1 & Parent1 -> Child2 , Etc...
// Multiple: Not Allowed Directly, Supported Through Interface
