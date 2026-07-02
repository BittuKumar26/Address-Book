import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddressBook addressBook = new AddressBook();

        ContactPerson person = new ContactPerson(
                "Bittu",
                "Singh",
                "Alpha Colony",
                "Noida",
                "UP",
                "201301",
                "9876543210",
                "bittu@gmail.com"
        );

        addressBook.addContact(person);

        System.out.println("Existing Contacts:");
        addressBook.displayContacts();

        System.out.print("\nEnter First Name to Edit: ");
        String name = sc.nextLine();

        addressBook.editContact(name);

        System.out.println("\nUpdated Contact:");
        addressBook.displayContacts();
 
    }
}