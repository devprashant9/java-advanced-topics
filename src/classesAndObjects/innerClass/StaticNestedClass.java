package classesAndObjects.innerClass;

public class StaticNestedClass {
    public static void main(String[] args) {
        Computer computer = new Computer("Lenovo", "3100G", "Windows");
    }
}

class Computer {
    private String brand;
    private String model;
    private OperatingSystem os;

    static class USB {
        private String type;

        public USB(String type) {
            this.type = type;
        }

        public static void displayInfor() {

        }
    }

    public Computer(String brand, String model, String osName) {
        this.brand = brand;
        this.model = model;
        this.os = new OperatingSystem(osName);
    }


    class OperatingSystem {
        private String osName;

        public OperatingSystem(String osName) {
            this.osName = osName;
        }

        public void displayInfo(){
            System.out.println("Computer Mode: " +model);
            System.out.println("Computer OS: " +osName);
        }
    }
}

// Static Nested Class or Static Inner Class
// 1. Belongs to Class Rather Than It's Instance
// 2. We Can Access It Via Class Name
// 3. One Copy is Created Only And Shared
// 4. Usually Created When Main There is Loose Coupling i.e. Computer & USB
// 5. USB Can Independently Exist As A Class EVen When Computer Does Not Exist
