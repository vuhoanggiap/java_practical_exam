public class Product {
    private int id;
    private String name;
    private String thumbnail;
    private double price;
    private int qty;
    private String description;

    public Product(int id, String name, String thumbnail, double price, int qty, String description) {
        this.id = id;
        this.name = name;
        this.thumbnail = thumbnail;
        setPrice(price);
        setQty(qty);
        this.description = description;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getThumbnail() {
        return thumbnail;
    }
    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            this.price = 0;
            System.out.println("Price cannot be negative!");
        }
    }

    public int getQty() {
        return qty;
    }
    public void setQty(int qty) {
        if (qty >= 0) {
            this.qty = qty;
        } else {
            this.qty = 0;
            System.out.println("Quantity cannot be negative!");
        }
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public void displayInfo() {
        System.out.println("Product Details");
        System.out.println("ID: " + id + " | Name: " + name + " | Price: " + price + " | Qty: " + qty);
        System.out.println("Description: " + description);
    }

    public boolean checkAvailability(int orderQty) {
        return orderQty > 0 && orderQty <= this.qty;
    }

    public double placeOrder(int orderQty) {
        if (checkAvailability(orderQty)) {
            this.qty -= orderQty;
            return orderQty * this.price;
        } else {
            System.out.println("Insufficient stock or invalid quantity.");
            return 0;
        }
    }
}