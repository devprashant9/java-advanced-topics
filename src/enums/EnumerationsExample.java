package enums;

public class EnumerationsExample {
    public static void main(String[] args) {
        // 1. Normal Way
        System.out.println("SUNDAY");
        System.out.println("MONDAY");
        System.out.println("SUNDAY");

        // 2. Using Class
        System.out.println(DayClass.MONDAY);
        System.out.println(DayClass.TUESDAY);

        // 3. Using Interface
        System.out.println(DayInterface.FRIDAY);

        // 4. Using Enums
        System.out.println(DayEnum.SATURDAY);
        System.out.println(DayEnum.MONDAY.ordinal()); // index

        DayEnum monday = DayEnum.MONDAY; // because of inner implementation
        System.out.println(monday.ordinal()); // from parent class
        System.out.println(monday.ordinal()); // from parent class

//        DayEnum monday1 = DayEnum.valueOf("MONDAY1"); // gives the value of present or else throws error
        monday.display();
    }
}
