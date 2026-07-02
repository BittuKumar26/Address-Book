import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddressBook addressBook = new AddressBook();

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

        addressBook.displayContacts();

        sc.close();
    }
}