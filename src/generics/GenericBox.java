package generics;

public class GenericBox<T>{
    private T value;

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

class Main1 {
    public static void main(String[] args) {
        GenericBox<Integer> genericBox = new GenericBox();
        genericBox.setValue(30);

        // String s = genericBox.getValue(); // Compile Time Check & Type Safety
        System.out.println(genericBox.getValue());
    }
}