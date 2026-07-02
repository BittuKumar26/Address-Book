import java.util.ArrayList;

public class AddressBook {

    private ArrayList<ContactPerson> contactList = new ArrayList<>();

    public void addContact(ContactPerson person) {
        contactList.add(person);
    }

    public void deleteContact(String firstName) {

        for (int i = 0; i < contactList.size(); i++) {

            if (contactList.get(i).getFirstName().equalsIgnoreCase(firstName)) {

                contactList.remove(i);
                System.out.println("Contact Deleted Successfully.");
                return;
            }
        }

        System.out.println("Contact Not Found.");
    }

    public void displayContacts() {

        if (contactList.isEmpty()) {
            System.out.println("Address Book is Empty.");
            return;
        }

        System.out.println("\n===== Contact List =====");

        for (ContactPerson person : contactList) {
            person.displayContact();
        }
    }
}