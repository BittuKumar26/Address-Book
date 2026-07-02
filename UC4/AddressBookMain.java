import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddressBook addressBook = new AddressBook();

        // Adding sample contacts
        addressBook.addContact(new ContactPerson(
                "Bittu", "Singh",
                "Alpha Colony",
                "Noida",
                "UP",
                "201301",
                "9876543210",
                "bittu@gmail.com"));

        addressBook.addContact(new ContactPerson(
                "Rahul", "Sharma",
                "Sector 62",
                "Noida",
                "UP",
                "201309",
                "9876500000",
                "rahul@gmail.com"));

        System.out.println("Contacts Before Deletion:");
        addressBook.displayContacts();

        System.out.print("\nEnter First Name to Delete: ");
        String name = sc.nextLine();

        addressBook.deleteContact(name);

        System.out.println("\nContacts After Deletion:");
        addressBook.displayContacts();
 
    }
}