import java.util.Scanner;



    class Node {
        int patientID;
        Node next;

        Node(int id) {
            patientID = id;
            next = null;
        }
    }
class HospitalPatientQueue {
    Node head = null;
    void insertBeginning(int id) {
        Node newNode = new Node(id);

        newNode.next = head;
        head = newNode;

        System.out.println(
            "Emergency Patient Registered Successfully");
    }

    void insertEnd(int id) {
        Node newNode = new Node(id);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Patient Registered Successfully");
    }

    void delete(int id) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.patientID == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null &&
               temp.next.patientID != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Patient Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    void search(int id) {
        Node temp = head;
        int position = 1;

        while (temp != null) {

            if (temp.patientID == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Patient Not Found");
    }

    void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        System.out.println("Current Patient Queue:");

        while (temp != null) {
            System.out.print(temp.patientID + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
public class Hospital{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalPatientQueue queue =
                new HospitalPatientQueue();

        int choice, id;

        do {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");

            System.out.print("\nEnter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.insertBeginning(id);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.insertEnd(id);
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.delete(id);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.search(id);
                    break;

                case 5:
                    queue.display();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
}
