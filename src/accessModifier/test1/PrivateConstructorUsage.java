package accessModifier.test1;

public class PrivateConstructorUsage {
    public static void main(String[] args) {
        // School school = new School(); // Not Allowed

        School ref = School.getInstance(); // Only 1 Object
    }
}

class School {
    private static School instance;

    private School() {

    }

    public static School getInstance() {
        if(instance == null) { // true only for first time
            return new School();
        }
        return instance; // all subsequent call returns existing instance
    }
}
