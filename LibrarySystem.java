import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class LibrarySystem {
    private static final Scanner input = new Scanner(System.in);

    static class Book {
        String name;
        String borrower;

        Book(String name) {
            this.name = name;
        }

        public String toString() {
            return name + " | " + (borrower == null ? "Available" : "Issued to " + borrower);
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

    public static void main(String[] args) {
        Map<String, Book> records = new LinkedHashMap<>();
        while (true) {
            System.out.println("\n1 Add book | 2 List | 3 Find | 4 Issue | 5 Return | 0 Exit");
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

            String id = read("Book ID");
            Book item = records.get(id);
            if (choice.equals("1")) {
                if (item != null) {
                    System.out.println("Duplicate ID.");
                    continue;
                }
                item = new Book(read("Title"));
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

            if (choice.equals("4")) {
                if (item.borrower != null) {
                    System.out.println("Already issued.");
                    continue;
                }
                item.borrower = read("Reader name");
            } else {
                if (item.borrower == null) {
                    System.out.println("Already available.");
                    continue;
                }
                item.borrower = null;
            }
            System.out.println(item);
        }
    }
}
