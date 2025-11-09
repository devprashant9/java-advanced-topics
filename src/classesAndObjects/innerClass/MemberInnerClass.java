package classesAndObjects.innerClass;

public class MemberInnerClass {

    public static void main(String[] args) {
        Car car = new Car("Safari", false);
        Car.Engine engine = car.new Engine();
        engine.start();
        engine.stop();
    }
}

class Car {
    private final String model;
    private boolean isEngineOn;

    public Car(String model, boolean isEngineOn) {
        this.model = model;
        this.isEngineOn = isEngineOn;
    }

    // below class is like a member model & isEngineOn
    class Engine {
        void start() {
            if (!isEngineOn) {
                isEngineOn = true;
                System.out.println(model + " Engine Started");
            } else {
                System.out.println(model + "Engine Already On");
            }
        }

        void stop() {
            if (isEngineOn) {
                isEngineOn = false;
                System.out.println(model + " Engine Stopped");
            } else {
                System.out.println(model + "Engine Already Stopped");
            }
        }
    }
}

// Requirement: I Want to Make an Engine Class So That I Can Access It When I am Creating Instances of Car Class

// MemberInnerClass: A Class That Acts Like a Variable Member

// In Other Case We Could Have Created a Separate Engine Class
// Need to Carry Reference of Car to Access Member and Methods. Dependency Injection Scenario.
// Then Work Upon It

// We Can See That Engine is Tightly Coupled And is Dependent on Class Car. Thus, If We Create Member Inner Class The Engine Class Can Always Access Its Members And Will Be Attached to Each Instance of Class Car
