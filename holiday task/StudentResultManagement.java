import java.util.ArrayList;
import java.util.Scanner;

public class StudentResultManagement {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q13();
        sc.close();
    }

    private static class Student {
            private int rollNumber;
            private String name;
            private int marks;

            void setDetails(int rollNumber, String name, int marks) {
                this.rollNumber = rollNumber;
                this.name = name;
                setMarks(marks);
            }

            void setMarks(int marks) {
                if (marks >= 0 && marks <= 100) this.marks = marks;
                else System.out.println("Invalid marks. Marks must be 0-100.");
            }

            int getMarks() { return marks; }

            String calculateGrade() {
                if (marks >= 90) return "A";
                if (marks >= 75) return "B";
                if (marks >= 60) return "C";
                return "Fail";
            }

            void display() {
                System.out.println("Roll Number: " + rollNumber);
                System.out.println("Student Name: " + name);
                System.out.println("Marks: " + getMarks());
                System.out.println("Grade: " + calculateGrade());
            }
        }

    private static void q13() {
            System.out.println("\nQ13 - STUDENT RESULT MANAGEMENT");
            System.out.print("Roll number: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Student name: ");
            String name = sc.nextLine();
            System.out.print("Marks: ");
            int marks = sc.nextInt();

            Student s = new Student();
            s.setDetails(roll, name, marks);
            s.display();
        }
}
