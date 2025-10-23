import java.util.ArrayList;
import java.util.Scanner;
class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Name: " + name + ", Phone: " + phone + ", Email: " + email;
    }
}
public class ContactManager {
    private static ArrayList<Contact> contacts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Welcome to Your Contact Management System ===");
            System.out.println("\t\t1. Add a new contact");
            System.out.println("\t\t2. Show all contacts");
            System.out.println("\t\t3. Update a contact");
            System.out.println("\t\t4. Remove a contact");
            System.out.println("\t\t5. Exit");
            System.out.print("Choose an option: ");
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> addContact();
                case 2 -> showContacts();
                case 3 -> updateContact();
                case 4 -> removeContact();
                case 5 -> System.out.println(" Thank you.");
                default -> System.out.println("That's not a valid choice. Try again.");
            }
        } while (choice != 5);
    }
    private static void addContact() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter email address: ");
        String email = scanner.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact saved successfully!");
    }
    private static void showContacts() {
        if (contacts.isEmpty()) {
            System.out.println("You have no contacts yet.");
            return;
        }
        System.out.println("\n\t--- Your Contacts Details---");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }
    private static void updateContact() {
        showContacts();
        if (contacts.isEmpty()) return;
        System.out.print("Enter the number of the contact you want to update: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;
        if (index < 0 || index >= contacts.size()) {
            System.out.println("Invalid number! Please try again.");
            return;
        }
        Contact contact = contacts.get(index);
        System.out.print("New name (" + contact.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) contact.setName(name);
        System.out.print("New phone (" + contact.getPhone() + "): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) contact.setPhone(phone);
        System.out.print("New email (" + contact.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) contact.setEmail(email);
        System.out.println("Contact updated successfully!");
    }
    private static void removeContact() {
        showContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter the number of the contact to remove: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        if (index < 0 || index >= contacts.size()) {
            System.out.println("Invalid number! Please try again.");
            return;
        }
        contacts.remove(index);
        System.out.println("Contact removed successfully!");
    }
}