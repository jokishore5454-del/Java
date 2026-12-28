import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagementApplication {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q18();
        sc.close();
    }

    private static void q18() {
            System.out.println("\nQ18 - CONTACT MANAGEMENT APPLICATION");
            System.out.print("Number of contacts: ");
            int n = sc.nextInt();
            sc.nextLine();
            ArrayList<String> contacts = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                System.out.print("Contact " + (i + 1) + ": ");
                contacts.add(sc.nextLine());
            }

            System.out.print("Name to search: ");
            String search = sc.nextLine();
            System.out.print("Old name to update: ");
            String oldName = sc.nextLine();
            System.out.print("New name: ");
            String newName = sc.nextLine();
            System.out.print("Name to delete: ");
            String delete = sc.nextLine();

            if (contacts.contains(search)) System.out.println("Contact Found: " + search);
            else System.out.println("Contact Not Found: " + search);

            int updateIndex = contacts.indexOf(oldName);
            if (updateIndex != -1) {
                contacts.set(updateIndex, newName);
                System.out.println("Contact Updated Successfully");
            } else {
                System.out.println("Contact to update not found.");
            }

            if (contacts.remove(delete)) System.out.println("Contact Deleted Successfully");
            else System.out.println("Contact to delete not found.");

            System.out.println("Final Contacts: " + contacts);
        }
}
