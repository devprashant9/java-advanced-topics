package generics;

public class ImplementContainer implements Container<String>{
    private String name;

    @Override
    public void add(String s) {
        name = s;
    }

    @Override
    public String get() {
        return name;
    }
}

class Main4 {
    public static void main(String[] args) {
        ImplementContainer implementContainer = new ImplementContainer();

    }
}
