import java.util.Scanner;
import java.util.HashMap;
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> products = new HashMap<>();
        HashMap<Integer, Double> prices = new HashMap<>();
        HashMap<Integer, Integer> cart = new HashMap<>();
        while (true) {
            System.out.println("1 Add product");
            System.out.println("2 View Product");
            System.out.println("3 Add to cart");
            System.out.println("4 Remove from cart");
            System.out.println("5 view cart");
            System.out.println("6 Total Bills");
            System.out.println("7 Exit");
            System.out.print("choice:");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter name: ");
                String name = sc.nextLine();
                System.out.println("Enter price: ");
                Double price = sc.nextDouble();
                products.put(id,name);
                prices.put(id,price);
                System.out.println("products Added");
            } else if (ch == 2) {
                for (int id : products.keySet()) {
                    System.out.println(id + " " + products.get(id) + " " + prices.get(id));
                }
            } else if (ch == 3) {
                System.out.println("Enter product id: ");
                int id = sc.nextInt();
                System.out.println("Enter quantity: ");
                int qty = sc.nextInt();
                if (products.containsKey(id)) {
                    cart.put(id, cart.getOrDefault(id, 0) + qty);
                    System.out.println("Added to cart");
                } else {
                    System.out.println("Invalid ID");
                }
            } else if (ch == 4) {
                System.out.println("enter products id: ");
                int id = sc.nextInt();
                cart.remove(id);
                System.out.println("Removed");
            } else if (ch == 5) {
                for (int id : cart.keySet()) {
                    int qty = cart.get(id);
                    double price = prices.get(id);
                    double sub = qty * price;
                    System.out.println(products.get(id));
                    System.out.println("Qty: " + qty);
                    System.out.println("SubTotal: " + sub);
                }
            } else if (ch == 6) {
                double total = 0;
                for (int id : cart.keySet()) {
                    total += cart.get(id) * prices.get(id);
                }
                System.out.println("Total Bill " + total);
            } else if (ch == 7) {
                break;
            }
        }
    }
}