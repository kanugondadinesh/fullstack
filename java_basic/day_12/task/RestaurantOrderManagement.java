import java.util.ArrayList;
class MenuItem {
    private int itemId;
    private String name;
    private double price;
    public MenuItem(int itemId, String name, double price) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
    }
    public int getItemId() { return itemId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public void displayItem() {
        System.out.println(itemId + ". " + name + " - Rs." + price);
    }
}
class Customer {
    private int customerId;
    private String name;
    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }
    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
}
class Order {
    private int orderId;
    private Customer customer;
    private ArrayList<MenuItem> items;
    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
    }
    public void addItem(MenuItem item) {
        if (item != null) items.add(item);
    }
    public double calculateSubtotal() {
        double subtotal = 0;
        for (MenuItem item : items) {
            subtotal += item.getPrice();
        }
        return subtotal;
    }
    public double calculateDiscount() {
        double subtotal = calculateSubtotal();
        return (subtotal >= 500) ? subtotal * 0.10 : 0.0;
    }
    public double calculateTotalBill() {
        return calculateSubtotal() - calculateDiscount();
    }
    public void displayOrderDetails() {
        System.out.println("Order #" + orderId + " | Customer: " + customer.getName());
        for (MenuItem item : items) {
            System.out.println("  - " + item.getName() + ": Rs." + item.getPrice());
        }
        System.out.println("Subtotal: Rs." + calculateSubtotal() + " | Discount: Rs." + calculateDiscount() + " | Final Bill: Rs." + calculateTotalBill());
    }
}
class Restaurant {
    private String restaurantName;
    private ArrayList<MenuItem> menu;
    private ArrayList<Order> orders;
    public Restaurant(String restaurantName) {
        this.restaurantName = restaurantName;
        this.menu = new ArrayList<>();
        this.orders = new ArrayList<>();
    }
    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }
    public MenuItem getMenuItemById(int id) {
        for (MenuItem item : menu) {
            if (item.getItemId() == id) return item;
        }
        return null;
    }
    public void displayMenu() {
        System.out.println("--- " + restaurantName + " Menu ---");
        for (MenuItem item : menu) item.displayItem();
    }
    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println("Order placed successfully!");
        order.displayOrderDetails();
    }
}
public class RestaurantOrderManagement {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("Spice Garden");
        restaurant.addMenuItem(new MenuItem(1, "Paneer Biryani", 280));
        restaurant.addMenuItem(new MenuItem(2, "Butter Naan", 60));
        restaurant.addMenuItem(new MenuItem(3, "Chicken Curry", 320));
        restaurant.addMenuItem(new MenuItem(4, "Mango Lassi", 90));
        restaurant.displayMenu();
        Customer c1 = new Customer(101, "Dinesh");
        Customer c2 = new Customer(102, "Arjun");
        Order o1 = new Order(1001, c1);
        o1.addItem(restaurant.getMenuItemById(1));
        o1.addItem(restaurant.getMenuItemById(3));
        restaurant.placeOrder(o1);
        Order o2 = new Order(1002, c2);
        o2.addItem(restaurant.getMenuItemById(2));
        o2.addItem(restaurant.getMenuItemById(4));
        restaurant.placeOrder(o2);
    }
}