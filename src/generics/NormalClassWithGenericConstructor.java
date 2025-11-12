package generics;

public class NormalClassWithGenericConstructor {

    public <T> NormalClassWithGenericConstructor(T value) {

    }

    public static void main(String[] args) {
        NormalClassWithGenericConstructor normalClassWithGenericConstructor = new NormalClassWithGenericConstructor("Prashant");
    }
}
