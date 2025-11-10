package accessModifier.test1;

public class Cat {
    private final String name;

    public Cat(String name) {
        this.name = name;
    }

    public void displayName() {
        System.out.println(this.name);
    }
}
