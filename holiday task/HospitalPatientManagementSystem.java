import java.util.ArrayList; import java.util.Scanner;

class Patient { private int patientId; private String patientName;
private int age;

    Patient(int patientId, String patientName, int age) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
    }

    int getPatientId() {
        return patientId;
    }

    String getPatientName() {
        return patientName;
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        this.age = age;
    }

    void display() {
        System.out.println(patientId + " "
                + patientName + " " + age);
    }

}

public class HospitalPatientManagementSystem { public static void main(String[] args) { Scanner sc
= new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Patient> patients = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();

            patients.add(new Patient(id, name, age));
        }

        // Search patient
        int searchId = sc.nextInt();

        boolean found = false;

        for (Patient p : patients) {
            if (p.getPatientId() == searchId) {
                System.out.print("Patient Found: ");
                p.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + searchId);
        }

        // Update patient age
        int updateId = sc.nextInt();
        int newAge = sc.nextInt();

        found = false;

        for (Patient p : patients) {
            if (p.getPatientId() == updateId) {
                p.setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + updateId);
        }

        // Remove patient
        int removeId = sc.nextInt();

        boolean removed = false;

        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getPatientId() == removeId) {
                patients.remove(i);
                System.out.println("Patient Removed Successfully");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("Patient Not Found: " + removeId);
        }

        // Display remaining patients
        System.out.println("Final Patient List:");

        for (Patient p : patients) {
            p.display();
        }

        sc.close();
    }

}
