package DAY10;
    class Data {
    private String customerName;
    private String phoneNumber;
    private String DataType;
    private int noofDays;
    private int priceperDay;

    public Data() {
        this.customerName = "";
        this.phoneNumber = "";
        this.DataType = "";
        this.noofDays = 0;
        this.priceperDay = 0;
    }

     public Data(String customerName) {
        this.customerName = customerName;
        this.phoneNumber = "";
        this.DataType = "";
        this.noofDays = 0;
        this.priceperDay = 0;
    }

    public Data(String customerName, String phoneNumber) {
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.DataType = "";
        this.noofDays = 0;
        this.priceperDay = 0;
    }

    public Data(String customerName, String phoneNumber,
                   String DataType, int noofDays, int priceperDay) {
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.DataType = DataType;
        this.noofDays = noofDays;
        this.priceperDay = priceperDay;
    }
        
    public int Total() {
        return noofDays * priceperDay;
    }

    void displayDataDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("PhoneNumber: " + phoneNumber);
        System.out.println("Data Type: " + DataType);
        System.out.println("Number of Days: " + noofDays);
        System.out.println("Price Per Day: " + priceperDay);
        System.out.println("Total Amount: " + Total());
        System.out.println("-------");
    }

}
public class InterNet {
    public static void main(String [] args) {
        Data d1 = new Data();
        Data d2 = new Data("vikash");
        Data d3 = new Data("ram", "8148602789");
        Data d4 = new Data("gokul", "9629085866", "5g", 30, 30);

        d1.displayDataDetails();
        d2.displayDataDetails();
        d3.displayDataDetails();
        d4.displayDataDetails();

        Data[] users = {d1,d2,d3,d4};

        Data max = users[0];
         for (int i = 1; i < users.length; i++) {
        if (users[i].Total() > max.Total()) {
            max = users[i];
        }
    }
     System.out.println("Max data used by:");
      max.displayDataDetails();
}

       
    }


   