import java.util.ArrayList;
import java.util.Scanner;

public class StudentAttendanceManagement {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q19();
        sc.close();
    }

    private static void q19() {
            System.out.println("\nQ19 - STUDENT ATTENDANCE MANAGEMENT");
            System.out.print("Number of students: ");
            int n = sc.nextInt();
            ArrayList<Integer> attendance = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                System.out.print("Student ID " + (i + 1) + ": ");
                attendance.add(sc.nextInt());
            }

            System.out.print("New student ID: ");
            int newStudent = sc.nextInt();
            System.out.print("Student ID to remove: ");
            int removeStudent = sc.nextInt();
            System.out.print("Student ID to search: ");
            int searchStudent = sc.nextInt();

            attendance.add(newStudent);
            System.out.println("Student Added: " + newStudent);

            if (attendance.remove(Integer.valueOf(removeStudent)))
                System.out.println("Student Removed: " + removeStudent);
            else
                System.out.println("Student to remove not found.");

            if (attendance.contains(searchStudent))
                System.out.println("Student " + searchStudent + " is Present");
            else
                System.out.println("Student " + searchStudent + " is Absent");

            System.out.println("Final Attendance: " + attendance);
        }
}
