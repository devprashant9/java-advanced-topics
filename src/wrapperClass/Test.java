package wrapperClass;

public class Test {
    public static void main(String[] args) {
        Student student = new Student(); // object1
        student.id = 1; // object1.id = 1
        fun(student); // object1
        System.out.println(student.id); // reference of object2
    }

    private static void fun(Student a) {
        Student student = new Student(); // object2
        student.id = 2; // object2.id = 2
        a = student; // object1 = object2
    }
}

class Student {
    public int id;
}
