package classesAndObjects.innerClass;

public class LocalInnerClass {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Sunshine Hotel", 10, 5);

        hotel.reservedRooms("Akshit", 2);
    }
}

class Hotel {
    private String name;
    private int totalRooms;
    private int reservedRooms;

    public Hotel(String name, int totalRooms, int reservedRooms) {
        this.name = name;
        this.totalRooms = totalRooms;
        this.reservedRooms = reservedRooms;
    }

    public void reservedRooms(String guestName, int numberOfRooms) {
        // Local Inner Class
        // Tightly Coupled And Strong Dependency
        // Cannot Be Accessed From Outside
        // Can Access Members of Outer Class
        // Data Remains Within a Class Enhancing Encapsulation
        class ReservationValidator {
                boolean validate() {
                    if(guestName == null || guestName.isEmpty()) {
                        System.out.println("Guest Name Empty");
                        return false;
                    }

                    if(numberOfRooms < 0) {
                        System.out.println("Rooms Cannot Be Negative");
                        return false;
                    }

                    if(reservedRooms + numberOfRooms > totalRooms) {
                        System.out.println("Less Rooms Are Available");
                        return false;
                    }
                    return true;
                }
        }
        ReservationValidator reservationValidator = new ReservationValidator();
        if(reservationValidator.validate()) {
            reservedRooms += numberOfRooms;
            System.out.println("Reservation Confirmed");
        } else {
            System.out.println("Reservation Failed");
        }
    }

}
