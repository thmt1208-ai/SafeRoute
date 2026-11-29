import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
public class ContactManager {
    private ArrayList<EmergencyContact> contacts;
    private static final String FILE_PATH = "data/contacts.txt"; 
    public ContactManager() {
        contacts = new ArrayList<>();
        loadContacts();
    }
    public void addContacts(String name, String phoneNumber) {
        EmergencyContact contact = new EmergencyContact(name, phoneNumber);
        contacts.add(contact);
        saveContacts();
    }
    public ArrayList<EmergencyContact> getContacts() {
        return contacts;
    }
    public void removeContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
            saveContacts();
        } else {
            System.out.println("Invalid contact index.");
        }
    }
    private void saveContacts() {
        try {
            File folder = new File("data");
            folder.mkdirs();
    
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH));
    
            for (EmergencyContact contact : contacts) {
                writer.println(contact.getName());
                writer.println(contact.getPhoneNumber());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Unable to save emergency contacts.");
        }
    }
    private void loadContacts() {
        File file = new File(FILE_PATH);
    
        if (!file.exists()) {
            return;
        }
    
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String name = scanner.nextLine();
                if (!scanner.hasNextLine()) {
                    break;
                }
                String phoneNumber = scanner.nextLine();
                contacts.add(new EmergencyContact(name, phoneNumber));
            }
        } catch (IOException e) {
            System.out.println("Unable to load emergency contacts.");
        }
    }
}