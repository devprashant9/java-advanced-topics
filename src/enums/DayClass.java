package enums;

// 1. Constant Values Using Class
public class DayClass {
    public static final String MONDAY = "MONDAY";
    public static final String TUESDAY = "TUESDAY";
    public static final String WEDNESDAY = "WEDNESDAY";
    public static final String THURSDAY = "THURSDAY";
    public static final String FRIDAY = "FRIDAY";
    public static final String SATURDAY = "SATURDAY";
}

// 2. Constant Values Using Interface
interface DayInterface {
    String MONDAY = "MONDAY";
    String TUESDAY = "TUESDAY";
    String WEDNESDAY = "WEDNESDAY";
    String THURSDAY = "THURSDAY";
    String FRIDAY = "FRIDAY";
    String SATURDAY = "SATURDAY";
}

// 3. Constant Values Enums
enum DayEnum {
    MONDAY("Sunday"),
    TUESDAY("Sunday"),
    WEDNESDAY("Sunday"),
    THURSDAY("Sunday"),
    FRIDAY("Sunday"),
    SATURDAY("Sunday"),
    SUNDAY("Sunday");

    private String name; // must be after enum constants or else will give error

    private DayEnum(String name){
        this.name = name;
    }
    // since it's a class internally we can define custom methods
    public void display(){
        System.out.println(this.name());
    }
}

// Behind The Scenes of Enum
// extends java.lang.Enum<DayEnum>
// creates instance variable objects for each values with name and ordinal number i.e. index (starts from 0)
// has a method that returns the value or else throws IllegalArgumentException
// enums created are basically instance thus we can pass arguments and assign values via constructor
// constructor should be private as we want things to be final
// we can also declare variable but should be done after CONSTANTS declaration
