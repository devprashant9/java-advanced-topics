package accessModifier.test1;

public class Animal {
    private final String name;
    protected String sound;

    public Animal(String name, String sound) {
        this.name = name;
        this.sound = sound;
    }

    public void display() { // needs to be public if using in different packages
        System.out.println("Name: " +this.name);
        System.out.println("Sound: " +this.sound);
    }
}
