import java.util.HashMap;
import java.util.Scanner;

public class PhoneBook {
    public static HashMap<String, String> phoneBook = new HashMap<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addContact() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();

        if (phoneBook.containsKey(name)) {
            System.out.println("Contact '" + name + "' already exists.");
        } else {
            phoneBook.put(name, phoneNumber);
            System.out.println("Contact added: " + name);
        }
    }

    public static void editContact() {
        System.out.print("\nEnter the name of the contact to edit: ");
        String name = scanner.nextLine();

        if (phoneBook.containsKey(name)) {
            System.out.print("Enter the new phone number for " + name + ": ");
            String newnumber = scanner.nextLine();

            String oldnumber = phoneBook.put(name, newnumber);

            System.out.println("Successfully updated " + name + "'s number from '" + oldnumber + "' to '" + newnumber + "'");
        } else {
            System.out.println("Contact '" + name + "' not found.");
        }
    }

    public static void deleteContact() {
        System.out.print("Enter name to delete: ");
        String name = scanner.nextLine();

        if (phoneBook.containsKey(name)) {
            phoneBook.remove(name);
            System.out.println("Contact '" + name + "' deleted.");
        } else {
            System.out.println("Contact '" + name + "' not found.");
        }
    }

    public static void searchContact() {
        System.out.print("Enter name to search: ");
        String name = scanner.nextLine();

        if (phoneBook.containsKey(name)) {
            System.out.println("Phone number for '" + name + "' = " + phoneBook.get(name));
        } else {
            System.out.println("Contact '" + name + "' not found.");
        }
    }

    public static void viewAllContacts() {
        if (phoneBook.isEmpty()) {
            System.out.println("Contact book is empty.");
        } else {
            System.out.println("All Contacts:");
            for (String name : phoneBook.keySet()) {
                System.out.println(name + " --> " + phoneBook.get(name));
            }
        }
    }
}
