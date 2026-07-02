import java.util.ArrayList;

public class AddressBook {

    private ArrayList<ContactPerson> contactList;

    public AddressBook() {
        contactList = new ArrayList<>();
    }

    public void addContact(ContactPerson person) {
        contactList.add(person);
        System.out.println("Contact Added Successfully!\n");
    }

    public void displayContacts() {

        if (contactList.isEmpty()) {
            System.out.println("No Contacts Available.");
            return;
        }

        System.out.println("\n===== Address Book =====");

        for (ContactPerson person : contactList) {
            person.displayContact();
        }
    }
}