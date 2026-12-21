package DAY10;
 
    class Items {
    private String customerName;
    private String productName;
    private String quantity;
    private int priceperunit;

    public Items() {
        this.customerName = "";
        this.productName = "";
        this.quantity = "";
        this.priceperunit = 0;
    }
     public Items(String customerName) {
        this.customerName = customerName;
        this.productName = "";
        this.quantity = "";
        this.priceperunit = 0;
    }
     public Items(String customerName,String productName) {
        this.customerName = customerName;
        this.productName = productName;
        this.quantity = "";
        this.priceperunit = 0;
    }
       public Items(String customerName,String productName,String quantity,int priceperunit) {
        this.customerName = customerName;
        this.productName = productName;
        this.quantity = quantity;
        this.priceperunit = priceperunit;
    }
     public int Total() {
        if (quantity == null || quantity.trim().isEmpty()) {
            return 0;
        }

        int qty = Integer.parseInt(
            quantity.trim().replace("kg", "")
        );

        return qty * priceperunit;
    }
       void displayItemsDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price Per Unit: " + priceperunit);
        System.out.println("Total Amount: " + Total());
        System.out.println("-------");
    }

}

public class Grossary {
    public static void main(String [] args) {
        Items i1 = new Items();
        Items i2 = new Items("vikash");
        Items i3 = new Items("ram", "milk");
        Items i4 = new Items("gokul", "rice","10kg",100);
        Items i5 = new Items("raja","sugar","2kg", 30);

        i1.displayItemsDetails();
        i2.displayItemsDetails();
        i3.displayItemsDetails();
        i4.displayItemsDetails();
        i5.displayItemsDetails();

          Items[] users = {i1,i2,i3,i4,i5};

        Items max = users[0];
         for (int i = 1; i < users.length; i++) {
        if (users[i].Total() > max.Total()) {
            max = users[i];
        }
    }
     System.out.println("Max price used by:");
      max.displayItemsDetails();
    }
}