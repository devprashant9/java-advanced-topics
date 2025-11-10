package accessModifier.test1;

public class Elephant extends Animal {

    public Elephant() {
        super("Elephant", "Elephant Sound");
    }

    public static void main(String[] args) {
        Animal elephant = new Elephant();
        elephant.display();
    }
}
