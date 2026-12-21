
package DAY10;

class Booking {
    private String customerName;
    private String roomNumber;
    private String roomType;
    private int noofDats;
    private int priceperDay;


    public Booking() {
        this.customerName = "";
        this.roomNumber = "";
        this.roomType = "";
        this.noofDats = 0;
        this.priceperDay = 0;
    }


    public Booking(String customerName) {
        this.customerName = customerName;
        this.roomNumber = "";
        this.roomType = "";
        this.noofDats = 0;
        this.priceperDay = 0;
    }


    public Booking(String customerName, String roomType) {
        this.customerName = customerName;
        this.roomNumber = "";
        this.roomType = roomType;
        this.noofDats = 0;
        this.priceperDay = 0;
    }

    public Booking(String customerName, String roomNumber,
                   String roomType, int noofDats, int priceperDay) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.noofDats = noofDats;
        this.priceperDay = priceperDay;
    }


    public int Total() {
        return noofDats * priceperDay;
    }


    void displayBookingDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Days: " + noofDats);
        System.out.println("Price Per Day: " + priceperDay);
        System.out.println("Total Amount: " + Total());
        System.out.println("----------------------");
    }
}

public class HotelRoom {
    public static void main(String[] args) {

        Booking b1 = new Booking();
        Booking b2 = new Booking("Arun");
        Booking b3 = new Booking("Kumar", "Deluxe");
        Booking b4 = new Booking("Rahul", "101", "Luxury", 3, 2000);

        b1.displayBookingDetails();
        b2.displayBookingDetails();
        b3.displayBookingDetails();
        b4.displayBookingDetails();
    }
}
