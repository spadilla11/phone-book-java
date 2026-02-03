import java.util.Scanner;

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

        String choice = PhoneBook.scanner.nextLine();

        if (choice.equals("1")){
            PhoneBook.addContact();
        } else if(choice.equals("2")){
            PhoneBook.editContact();
        } else if (choice.equals("3")){
            PhoneBook.deleteContact();
        } else if (choice.equals("4")){
            PhoneBook.viewAllContacts();
        } else if (choice.equals("5")) {
            PhoneBook.searchContact();
        } else if (choice.equals("6")){
            System.out.println("You are leaving the program..BYE!");
            break;
        }

    }
}
