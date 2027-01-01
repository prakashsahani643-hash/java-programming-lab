import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class InventorySystem {
    private static final Scanner input = new Scanner(System.in);

    static class Product {
        String name;
        int stock;

        Product(String name) {
            this.name = name;
        }

        public String toString() {
            return name + " | " + ("Stock: " + stock);
        }
    }

    private static String read(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            if (!input.hasNextLine()) System.exit(0);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field is required.");
        }
    }

    private static int number(String prompt, int min, int max) {
        while (true) {
            String value = read(prompt);
            try {
                int n = Integer.parseInt(value);
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {
                // Use the same prompt for invalid and out-of-range numbers.
            }
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }

    public static void main(String[] args) {
        Map<String, Product> records = new LinkedHashMap<>();
        while (true) {
            System.out.println("\n1 Add product | 2 List | 3 Find | 4 Receive | 5 Sell | 0 Exit");
            String choice = read("Option");
            if (choice.equals("0")) return;
            if (!choice.matches("[1-5]")) {
                System.out.println("Invalid option.");
                continue;
            }
            if (choice.equals("2")) {
                if (records.isEmpty()) System.out.println("No records.");
                records.forEach((id, entry) -> System.out.println(id + " | " + entry));
                continue;
            }

            String id = read("Product ID");
            Product item = records.get(id);
            if (choice.equals("1")) {
                if (item != null) {
                    System.out.println("Duplicate ID.");
                    continue;
                }
                item = new Product(read("Product name"));
                item.stock = number("Opening stock", 0, Integer.MAX_VALUE);
                records.put(id, item);
                System.out.println("Added: " + item);
                continue;
            }
            if (item == null) {
                System.out.println("Record not found.");
                continue;
            }
            if (choice.equals("3")) {
                System.out.println(item);
                continue;
            }

            int quantity = number("Quantity", 1, Integer.MAX_VALUE);
            if (choice.equals("4")) {
                if (quantity > Integer.MAX_VALUE - item.stock) {
                    System.out.println("Stock limit exceeded.");
                    continue;
                }
                item.stock += quantity;
            } else {
                if (quantity > item.stock) {
                    System.out.println("Insufficient stock.");
                    continue;
                }
                item.stock -= quantity;
            }
            System.out.println(item);
        }
    }
}
