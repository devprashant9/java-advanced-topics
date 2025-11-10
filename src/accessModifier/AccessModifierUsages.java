package accessModifier;

import accessModifier.test1.Cat;
import accessModifier.test2.Dog;


public class AccessModifierUsages {
    public static void main(String[] args) {
        Cat cat = new Cat("Billi"); // Public But Accessed From Different Package Location
         // System.out.println(cat.name); // Not Allowed Because Private
        cat.displayName(); // Allowed Method Because Public

        Dog dog = new Dog(); // Public But Accessed From Different Package Location

         // Book book = new Book(); // Default And Can't Be Accessed From Different Package Location
    }
}

// Access Modifier
// Keyword That Represents Visibility of Class, Variables and Methods, Constructors
// Available Keywords: public, private, protected, default

// default
// It's Not a Keyword.
// If We Don't Use Any Access Modifier Than It's Interpreted as Default

// Only That Class Can Be Public Which Matches The File Name or Class Needs to Have Default
// Top Level Class Can Only Be Public or Default

// Public: Same Class, Same Package, Different Packages
// Private: Same Class
// Protected: Same Class, Child Class in Same Package, Child Class in Different Package
// Default: Same Class Same Package