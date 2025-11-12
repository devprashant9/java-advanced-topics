package generics;

class Parent {

}

interface GrandParent {

}

interface GrandParent2 {

}

public class MultipleBoundType<T extends Parent & GrandParent, GrandParent2> {
}
