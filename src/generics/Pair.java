package generics;

public class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}


class Main2 {
    public static void main(String[] args) {
        Pair<Integer, Integer> pair = new Pair<>(4, 5);
        System.out.println(pair.getKey());
        System.out.println(pair.getValue());
    }
}