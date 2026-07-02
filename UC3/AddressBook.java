import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {

    private ArrayList<ContactPerson> contactList = new ArrayList<>();

    public void addContact(ContactPerson person) {
        contactList.add(person);
    }

    public void editContact(String firstName) {

        Scanner sc = new Scanner(System.in);

        for (ContactPerson person : contactList) {

            if (person.getFirstName().equalsIgnoreCase(firstName)) {

                System.out.println("Enter New Address:");
                String address = sc.nextLine();

                System.out.println("Enter New City:");
                String city = sc.nextLine();

                System.out.println("Enter New State:");
                String state = sc.nextLine();

                System.out.println("Enter New Zip:");
                String zip = sc.nextLine();

                System.out.println("Enter New Phone:");
                String phone = sc.nextLine();

                System.out.println("Enter New Email:");
                String email = sc.nextLine();

                person.editContact(address, city, state, zip, phone, email);

                System.out.println("Contact Updated Successfully.");
                return;
            }
        }

        System.out.println("Contact Not Found.");
    }

    public void displayContacts() {

        for (ContactPerson person : contactList) {
            person.displayContact();
        }
    }
}