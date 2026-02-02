import java.util.HashMap;
import java.util.Scanner;

public class Main {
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
            System.out.println("Phone number for '" + name + "' hf= " + phoneBook.get(name));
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

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Contact Book Menu ---");
            System.out.println("Enter the number of the action you want to make.");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. View All Contacts");
            System.out.println("5. Search Contact");
            System.out.println("6. Exit The Program");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")){
                addContact();
            } else if(choice.equals("2")){
                editContact();
            } else if (choice.equals("3")){
                deleteContact();
            } else if (choice.equals("4")){
                viewAllContacts();
            } else if (choice.equals("5")) {
                searchContact();
            } else if (choice.equals("6")){
                System.out.println("You are leaving the program..BYE!");
                break;
            }

        }
    }
}
