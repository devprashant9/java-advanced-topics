package generics;

public class Box {
    private Object value;

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}

class Main {
    public static void main(String[] args) {
        Box box = new Box();
        box.setValue(10);

        // int i = box.getValue(); // Needs Casting
        int i = (Integer) box.getValue();
        System.out.println(i);

        String j = (String) box.getValue(); // I Can Make This Mistake Unknowingly. It Will Give RunTime Error

        // Solution is We Need To Have Generic Type on Box1. Then It Will Work Like ArrayList

        // We Can Add Generic Types To Class, Interface or MethodsWith Placeholders, For The Data Type They Will Work With
    }
}