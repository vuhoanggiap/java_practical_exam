import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("PRODUCT MANAGEMENT SYSTEM");

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Image Path (Thumbnail): ");
        String thumbnail = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity in Stock: ");
        int qty = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        Product myProduct = new Product(id, name, thumbnail, price, qty, description);

        System.out.println("\nInitial Product Information ");
        myProduct.displayInfo();

        System.out.print("\nEnter desired order quantity: ");
        int orderQty = sc.nextInt();

        if (myProduct.checkAvailability(orderQty)) {
            double totalBill = myProduct.placeOrder(orderQty);
            System.out.println("Order has been placed!");
            System.out.println("Total Price: $" + totalBill);
            System.out.println("Remaining Stock: " + myProduct.getQty());
        } else {
            System.out.println("Not enough stock available or invalid quantity.");
        }

        sc.close();
    }
}