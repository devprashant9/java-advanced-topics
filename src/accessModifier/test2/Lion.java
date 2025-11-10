package accessModifier.test2;

import accessModifier.test1.Animal;

public class Lion extends Animal {
    public Lion() {
        super("Lion", "Roar");
    }

    public static void main(String[] args) {
        Animal lion = new Lion();
        lion.display();
    }
}
