import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        char choice;

        do {

            System.out.println("Enter Contact Details");

            System.out.print("First Name : ");
            String firstName = sc.nextLine();

            System.out.print("Last Name : ");
            String lastName = sc.nextLine();

            System.out.print("Address : ");
            String address = sc.nextLine();

            System.out.print("City : ");
            String city = sc.nextLine();

            System.out.print("State : ");
            String state = sc.nextLine();

            System.out.print("Zip : ");
            String zip = sc.nextLine();

            System.out.print("Phone Number : ");
            String phone = sc.nextLine();

            System.out.print("Email : ");
            String email = sc.nextLine();

            ContactPerson person = new ContactPerson(
                    firstName,
                    lastName,
                    address,
                    city,
                    state,
                    zip,
                    phone,
                    email
            );

            addressBook.addContact(person);

            System.out.print("Do you want to add another contact? (Y/N): ");
            choice = sc.next().charAt(0);
            sc.nextLine(); // Clear input buffer

        } while (choice == 'Y' || choice == 'y');

        addressBook.displayContacts();

        sc.close();
    }
}