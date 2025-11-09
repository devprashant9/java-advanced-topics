package classesAndObjects.topLevelClass;

public class ThisKeyword {
    public static void main(String[] args) {

        Car car1 = new Car("Mercedes");
        System.out.println(car1.model); // this -> points to car1 i.e. follows context of car1
        car1.printName();

        Car car2 = new Car("Mahindra");
        System.out.println(car2.model); // this -> points to car2 i.e. follows context of car2
        car2.printName();

        // methods can be chained by returning this from the function
    }
}

class Car {
    String model;

    public Car(String name) {
        this.model = name;
    }

    public void printName() {
        System.out.println(this.model); // this -> points to current object
    }
}
