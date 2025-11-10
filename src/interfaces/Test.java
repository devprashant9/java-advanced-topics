package interfaces;

public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.sleep();
        System.out.println(Dog.MAX_AGE);
        System.out.println(Animal.MAX_AGE);

        Animal dog1 = new Dog(); // This is Also Allowed

        Animal.info();

        SmartPhone smartPhone = new SmartPhone();
        smartPhone.clickPhoto();
        smartPhone.playMusic();
    }
}

// Interface
// BluePrint for Class
// Contains Only Abstract Methods and Static Final Constants
// Used to Achieve Multiple Inheritance
// Used to Achieve Pure Abstraction
// Methods in "interface" Are By Default Public and Abstract
// Cannot Make Objects ob "abstract" Class as They Have No Implementation
// We Can Access Its Data Members Via Interface Name
// Similarly It Can't Have Constructor As Well
// A Class Can Implement Multiple interfaces
// Interface Members Are By Default Public, Abstract and Final

// Later Version of Java 8
// Interface Can Have Static And Default Methods
// Can Be Accessed Only Through "interface"
// It Increases Flexibility

// Default Methods
// Helps to Declare Concrete Methods
// Becomes Part of Instance
// Use Case: If We Want To Introduce An Extra Method in Interface Then We Need To Implement That Too
// We Can Get Rid Of This Problem By Using default Method, Then All Class Won't Require To Implement It
