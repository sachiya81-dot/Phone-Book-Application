import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PhoneBook {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Map<String, String> phoneBook = new HashMap<>();

        while (true) {
            System.out.print("> ");
            String command = scanner.next();

            if (command.equals("add")) {
                String name = scanner.next();
                String number = scanner.next();
                phoneBook.put(number, name);
                System.out.println("Contact added.");

            } else if (command.equals("find")) {
                String number = scanner.next();
                if (phoneBook.containsKey(number)) {
                    System.out.println(phoneBook.get(number));
                } else {
                    System.out.println("Not found.");
                }

            } else if (command.equals("delete")) {
                String number = scanner.next();
                phoneBook.remove(number);
                System.out.println("Contact deleted.");

            } else if (command.equals("quit")) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Unknown command.");
            }
        }
        scanner.close();
    }
}
