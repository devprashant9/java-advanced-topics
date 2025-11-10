package accessModifier.test1;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("Meow"); // Public But Accessed From Same Package Location
        Book book = new Book(); // Default But Accessed From Same Package Location
    }
}
