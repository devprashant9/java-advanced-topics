package oops.abstraction;

public class Test {
    public static void main(String[] args) {

            Dog dog = new Dog();
            Animal dog1 = new Dog();

//        Animal animal = new Animal(); // Not Allowed
    }
}

// Abstraction
// Use "abstract" Keyword to Make a Class or a Method "abstract
// An abstract Class Can Contain abstract & concrete Methods As Well or May Not Contain Them
// It Can Contain Constructors As Well
// Opposite is Not Possible
// abstract Methods Must Be Implemented By Child Class Or Handed to Sub Child By Declaring Self as Abstract
// We Cannot Create Object of abstract Class as They Have Un-Implemented Methods
// We Can Take Reference of abstract Class to Create Object of Class That Extends