package packages;

import packages.test1.Cat;
// import packages.test2.Cat; // Not Allowed As JVM Doesn't Know Which "Cat" One to Consider When Being Put Into Use

public class PackagesUsage {
    public static void main(String[] args) {
         //Cat cat = new Cat(); // This is Not Allowed Because JVM is Confused From Which Package to Import

        Cat cat = new Cat(); // Allowed After Importing "test1" Package
        Cat cat2 = new Cat(); // Picks From Currently Included Package in File i.e. From "test1" Package Only

        packages.test2.Cat cat3 = new packages.test2.Cat(); // Same, Class Name So Fully Qualified Path From Parent

        packages.test1.Cat cat4 = new packages.test1.Cat(); // This Also Works, No Conflicts

        System.out.println(Math.PI); // Math Class is Being Loaded By java.lang Because It's Auto Imported
        System.out.println("Hello World"); // Same for This "System" Also
    }
}

// We Have Two Different Packages test1 & test2 With Same Class Name i.e. Cat
// IDE is Not Giving Any Error
// If I Want to Create a New Class Name With Cat Only, IDE Will Not Allow This Action


// Packages
// Acts Like a Folder to Organize Java Files
// No Two Class With Same Name Can Appear in Same Package
// Packages Names Are Always Unique Globally
// Usually Reverse of Domain Name Are Packages Names Because One Domain is Related to One Identity Across Globe
// Thus, EVen If Someone Has Used Same Class Names But Packages Are Different, JVM Understands Which Class File to Load
// Use Fully Qualified Path When Multiple Packages Have Files With Same Class Names
// java.lang Package Gets Imported By Default in Each Java Class
// Packages Are Basically NameSpaces in Java

// Class Path: Current Working Directory
// Java Tries to Look For The File in Current Working Directory If We Don't Specify Actual path

// Packages Naming Convention
// Reverse of Domain Name + Project Name
// in.devprashant.ecommerce
// All LowerCase


