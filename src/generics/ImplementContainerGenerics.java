package generics;

public class ImplementContainerGenerics<T> implements Container<T>{

    @Override
    public void add(T t) {

    }

    @Override
    public T get() {
        return null;
    }
}

class Main3 {
    public static void main(String[] args) {
        ImplementContainerGenerics<Number>  implementContainerGenerics = new ImplementContainerGenerics<>();

    }
}
